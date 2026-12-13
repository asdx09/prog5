import { AllergenDto } from './allergen.model';

export interface DishDto {
  id: number;
  name: string;
  description: string | null;
  price: number;
  imageUrl: string | null;
  available: boolean;
  categoryId: number;
  categoryName: string;
  allergens: AllergenDto[];
}

export interface DishSaveDto {
  name: string;
  description: string | null;
  price: number;
  imageUrl: string | null;
  available: boolean;
  categoryId: number;
  allergenIds: number[];
}
