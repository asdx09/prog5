import { DishDto } from './dish.model';

export interface DailyMenuDto {
  id: number;
  date: string; 
  price: number | null;
  dishes: DishDto[];
}

export interface DailyMenuSaveDto {
  date: string; 
  price: number | null;
  dishIds: number[];
}
