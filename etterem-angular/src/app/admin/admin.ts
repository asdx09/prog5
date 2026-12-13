import { Component, inject, OnInit, signal } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { Router } from '@angular/router';
import { AdminService } from '../services/admin.service';
import { AuthService } from '../services/auth.service';
import { AllergenDto } from '../models/allergen.model';
import { CategoryDto, CategorySaveDto } from '../models/category.model';
import { DishDto, DishSaveDto } from '../models/dish.model';
import { DailyMenuDto, DailyMenuSaveDto } from '../models/daily-menu.model';

type Tab = 'dishes' | 'categories' | 'menus' | 'allergens';

function isoDate(d: Date): string {
  const m = String(d.getMonth() + 1).padStart(2, '0');
  const day = String(d.getDate()).padStart(2, '0');
  return `${d.getFullYear()}-${m}-${day}`;
}

@Component({
  selector: 'app-admin',
  imports: [FormsModule, DecimalPipe],
  templateUrl: './admin.html',
  styleUrl: './admin.css',
})
export class Admin implements OnInit {
  private readonly adminService = inject(AdminService);
  private readonly auth = inject(AuthService);
  private readonly router = inject(Router);

  readonly tab = signal<Tab>('dishes');
  readonly error = signal<string | null>(null);

  readonly dishes = signal<DishDto[]>([]);
  readonly categories = signal<CategoryDto[]>([]);
  readonly allergens = signal<AllergenDto[]>([]);
  readonly menus = signal<DailyMenuDto[]>([]);

  editingDishId: number | null = null;
  dishForm: DishSaveDto = this.emptyDish();

  editingCategoryId: number | null = null;
  categoryForm: CategorySaveDto = { name: '' };

  editingMenuId: number | null = null;
  menuForm: DailyMenuSaveDto = this.emptyMenu();
  menuFrom = isoDate(new Date());
  menuTo = isoDate(new Date(Date.now() + 13 * 24 * 60 * 60 * 1000));

  newAllergenName = '';

  ngOnInit(): void {
    this.loadDishes();
    this.loadCategories();
    this.loadAllergens();
    this.loadMenus();
  }

  logout(): void {
    this.auth.logout();
    this.router.navigate(['/admin/login']);
  }

  selectTab(tab: Tab): void {
    this.tab.set(tab);
    this.error.set(null);
  }


  loadDishes(): void {
    this.adminService.getDishes().subscribe({ next: d => this.dishes.set(d), error: e => this.showError(e) });
  }

  loadCategories(): void {
    this.adminService.getCategories().subscribe({ next: c => this.categories.set(c), error: e => this.showError(e) });
  }

  loadAllergens(): void {
    this.adminService.getAllergens().subscribe({ next: a => this.allergens.set(a), error: e => this.showError(e) });
  }

  loadMenus(): void {
    this.adminService.getDailyMenus(this.menuFrom, this.menuTo).subscribe({
      next: m => this.menus.set([...m].sort((a, b) => a.date.localeCompare(b.date))),
      error: e => this.showError(e),
    });
  }


  editDish(dish: DishDto): void {
    this.editingDishId = dish.id;
    this.dishForm = {
      name: dish.name,
      description: dish.description,
      price: dish.price,
      imageUrl: dish.imageUrl,
      available: dish.available,
      categoryId: dish.categoryId,
      allergenIds: dish.allergens.map(a => a.id),
    };
  }

  resetDishForm(): void {
    this.editingDishId = null;
    this.dishForm = this.emptyDish();
  }

  toggleDishAllergen(id: number, checked: boolean): void {
    const ids = this.dishForm.allergenIds.filter(x => x !== id);
    this.dishForm.allergenIds = checked ? [...ids, id] : ids;
  }

  saveDish(): void {
    const request = this.editingDishId === null
      ? this.adminService.createDish(this.dishForm)
      : this.adminService.updateDish(this.editingDishId, this.dishForm);
    request.subscribe({
      next: () => { this.resetDishForm(); this.loadDishes(); this.error.set(null); },
      error: e => this.showError(e),
    });
  }

  toggleAvailable(dish: DishDto): void {
    this.adminService.setDishAvailable(dish.id, !dish.available).subscribe({
      next: () => this.loadDishes(),
      error: e => this.showError(e),
    });
  }

  deleteDish(dish: DishDto): void {
    if (!confirm(`Biztosan törlöd: ${dish.name}?`)) return;
    this.adminService.deleteDish(dish.id).subscribe({
      next: () => this.loadDishes(),
      error: e => this.showError(e),
    });
  }


  editCategory(c: CategoryDto): void {
    this.editingCategoryId = c.id;
    this.categoryForm = { name: c.name };
  }

  resetCategoryForm(): void {
    this.editingCategoryId = null;
    this.categoryForm = { name: '' };
  }

  saveCategory(): void {
    const request = this.editingCategoryId === null
      ? this.adminService.createCategory(this.categoryForm)
      : this.adminService.updateCategory(this.editingCategoryId, this.categoryForm);
    request.subscribe({
      next: () => { this.resetCategoryForm(); this.loadCategories(); this.loadDishes(); this.error.set(null); },
      error: e => this.showError(e),
    });
  }

  deleteCategory(c: CategoryDto): void {
    if (!confirm(`Biztosan törlöd a(z) ${c.name} kategóriát?`)) return;
    this.adminService.deleteCategory(c.id).subscribe({
      next: () => this.loadCategories(),
      error: e => this.showError(e),
    });
  }


  editMenu(menu: DailyMenuDto): void {
    this.editingMenuId = menu.id;
    this.menuForm = { date: menu.date, price: menu.price, dishIds: menu.dishes.map(d => d.id) };
  }

  resetMenuForm(): void {
    this.editingMenuId = null;
    this.menuForm = this.emptyMenu();
  }

  toggleMenuDish(id: number, checked: boolean): void {
    const ids = this.menuForm.dishIds.filter(x => x !== id);
    this.menuForm.dishIds = checked ? [...ids, id] : ids;
  }

  saveMenu(): void {
    const request = this.editingMenuId === null
      ? this.adminService.createDailyMenu(this.menuForm)
      : this.adminService.updateDailyMenu(this.editingMenuId, this.menuForm);
    request.subscribe({
      next: () => { this.resetMenuForm(); this.loadMenus(); this.error.set(null); },
      error: e => this.showError(e),
    });
  }

  deleteMenu(menu: DailyMenuDto): void {
    if (!confirm(`Biztosan törlöd a(z) ${menu.date} menüt?`)) return;
    this.adminService.deleteDailyMenu(menu.id).subscribe({
      next: () => this.loadMenus(),
      error: e => this.showError(e),
    });
  }

  menuDishNames(menu: DailyMenuDto): string {
    return menu.dishes.map(d => d.name).join(', ');
  }


  addAllergen(): void {
    const name = this.newAllergenName.trim();
    if (!name) return;
    this.adminService.createAllergen(name).subscribe({
      next: () => { this.newAllergenName = ''; this.loadAllergens(); },
      error: e => this.showError(e),
    });
  }

  deleteAllergen(a: AllergenDto): void {
    if (!confirm(`Biztosan törlöd: ${a.name}?`)) return;
    this.adminService.deleteAllergen(a.id).subscribe({
      next: () => this.loadAllergens(),
      error: e => this.showError(e),
    });
  }


  private emptyDish(): DishSaveDto {
    return { name: '', description: '', price: 0, imageUrl: '', available: true, categoryId: 0, allergenIds: [] };
  }

  private emptyMenu(): DailyMenuSaveDto {
    return { date: isoDate(new Date()), price: null, dishIds: [] };
  }

  private showError(err: HttpErrorResponse): void {
    const body = err.error;
    if (body && typeof body === 'object') {
      this.error.set(body.error ?? Object.entries(body).map(([k, v]) => `${k}: ${v}`).join(', '));
    } else {
      this.error.set(`Hiba történt (${err.status}).`);
    }
  }
}
