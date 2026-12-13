import { inject, Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CategoryDto } from '../models/category.model';
import { AllergenDto } from '../models/allergen.model';
import { DishDto } from '../models/dish.model';
import { DailyMenuDto } from '../models/daily-menu.model';


@Injectable({
  providedIn: 'root'
})
export class DishService {

  private readonly http = inject(HttpClient);

  private readonly basePath = '/api';

  getCategories(): Observable<CategoryDto[]> {
    return this.http.get<CategoryDto[]>(`${this.basePath}/categories`);
  }

  getAllergens(): Observable<AllergenDto[]> {
    return this.http.get<AllergenDto[]>(`${this.basePath}/allergens`);
  }

  getDishes(categoryId?: number): Observable<DishDto[]> {
    let params = new HttpParams();
    if (categoryId != null) {
      params = params.set('categoryId', categoryId);
    }
    return this.http.get<DishDto[]>(`${this.basePath}/dishes`, { params });
  }

  getDish(id: number): Observable<DishDto> {
    return this.http.get<DishDto>(`${this.basePath}/dishes/${id}`);
  }

  getTodayMenu(): Observable<DailyMenuDto> {
    return this.http.get<DailyMenuDto>(`${this.basePath}/daily-menus/today`);
  }

  getMenuByDate(date: string): Observable<DailyMenuDto> {
    return this.http.get<DailyMenuDto>(`${this.basePath}/daily-menus`, { params: { date } });
  }
}
