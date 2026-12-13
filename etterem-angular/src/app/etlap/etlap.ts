import { Component, computed, inject, OnInit, signal } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { DishService } from '../services/dish.service';
import { CategoryDto } from '../models/category.model';
import { DishDto } from '../models/dish.model';
import { DailyMenuDto } from '../models/daily-menu.model';

@Component({
  selector: 'app-etlap',
  imports: [DecimalPipe],
  templateUrl: './etlap.html',
  styleUrl: './etlap.css',
})
export class Etlap implements OnInit {
  private readonly dishService = inject(DishService);

  readonly categories = signal<CategoryDto[]>([]);
  readonly dishes = signal<DishDto[]>([]);
  readonly todayMenu = signal<DailyMenuDto | null>(null);
  readonly todayMenuMissing = signal(false);
  readonly selectedCategoryId = signal<number | null>(null);
  readonly error = signal<string | null>(null);

  readonly groups = computed(() => {
    const selected = this.selectedCategoryId();
    return this.categories()
      .filter(c => selected === null || c.id === selected)
      .map(c => ({ category: c, dishes: this.dishes().filter(d => d.categoryId === c.id) }))
      .filter(g => g.dishes.length > 0);
  });

  ngOnInit(): void {
    this.dishService.getCategories().subscribe({
      next: data => this.categories.set(data),
      error: () => this.error.set('Nem sikerült betölteni a kategóriákat.'),
    });
    this.dishService.getDishes().subscribe({
      next: data => this.dishes.set(data),
      error: () => this.error.set('Nem sikerült betölteni az étlapot.'),
    });
    this.dishService.getTodayMenu().subscribe({
      next: data => this.todayMenu.set(data),
      error: () => this.todayMenuMissing.set(true),
    });
  }

  selectCategory(id: number | null): void {
    this.selectedCategoryId.set(id);
  }
}
