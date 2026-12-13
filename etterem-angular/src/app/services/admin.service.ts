import { inject, Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AllergenDto } from '../models/allergen.model';
import { CategoryDto, CategorySaveDto } from '../models/category.model';
import { DishDto, DishSaveDto } from '../models/dish.model';
import { DailyMenuDto, DailyMenuSaveDto } from '../models/daily-menu.model';

@Injectable({
  providedIn: 'root'
})
export class AdminService {

  private readonly http = inject(HttpClient);

  private readonly basePath = '/api/admin';

  me(): Observable<{ username: string }> {
    return this.http.get<{ username: string }>(`${this.basePath}/me`);
  }

  getDishes(): Observable<DishDto[]> {
    return this.http.get<DishDto[]>(`${this.basePath}/dishes`);
  }

  getDish(id: number): Observable<DishDto> {
    return this.http.get<DishDto>(`${this.basePath}/dishes/${id}`);
  }

  createDish(dish: DishSaveDto): Observable<DishDto> {
    return this.http.post<DishDto>(`${this.basePath}/dishes`, dish);
  }

  updateDish(id: number, dish: DishSaveDto): Observable<DishDto> {
    return this.http.put<DishDto>(`${this.basePath}/dishes/${id}`, dish);
  }

  setDishAvailable(id: number, value: boolean): Observable<DishDto> {
    const params = new HttpParams().set('value', value);
    return this.http.patch<DishDto>(`${this.basePath}/dishes/${id}/available`, null, { params });
  }

  deleteDish(id: number): Observable<void> {
    return this.http.delete<void>(`${this.basePath}/dishes/${id}`);
  }

  getCategories(): Observable<CategoryDto[]> {
    return this.http.get<CategoryDto[]>(`${this.basePath}/categories`);
  }

  getCategory(id: number): Observable<CategoryDto> {
    return this.http.get<CategoryDto>(`${this.basePath}/categories/${id}`);
  }

  createCategory(category: CategorySaveDto): Observable<CategoryDto> {
    return this.http.post<CategoryDto>(`${this.basePath}/categories`, category);
  }

  updateCategory(id: number, category: CategorySaveDto): Observable<CategoryDto> {
    return this.http.put<CategoryDto>(`${this.basePath}/categories/${id}`, category);
  }

  deleteCategory(id: number): Observable<void> {
    return this.http.delete<void>(`${this.basePath}/categories/${id}`);
  }

  getDailyMenus(from: string, to: string): Observable<DailyMenuDto[]> {
    const params = new HttpParams().set('from', from).set('to', to);
    return this.http.get<DailyMenuDto[]>(`${this.basePath}/daily-menus`, { params });
  }

  getDailyMenu(id: number): Observable<DailyMenuDto> {
    return this.http.get<DailyMenuDto>(`${this.basePath}/daily-menus/${id}`);
  }

  createDailyMenu(menu: DailyMenuSaveDto): Observable<DailyMenuDto> {
    return this.http.post<DailyMenuDto>(`${this.basePath}/daily-menus`, menu);
  }

  updateDailyMenu(id: number, menu: DailyMenuSaveDto): Observable<DailyMenuDto> {
    return this.http.put<DailyMenuDto>(`${this.basePath}/daily-menus/${id}`, menu);
  }

  deleteDailyMenu(id: number): Observable<void> {
    return this.http.delete<void>(`${this.basePath}/daily-menus/${id}`);
  }

  getAllergens(): Observable<AllergenDto[]> {
    return this.http.get<AllergenDto[]>(`${this.basePath}/allergens`);
  }

  createAllergen(name: string): Observable<AllergenDto> {
    return this.http.post<AllergenDto>(`${this.basePath}/allergens`, { name });
  }

  deleteAllergen(id: number): Observable<void> {
    return this.http.delete<void>(`${this.basePath}/allergens/${id}`);
  }
}
