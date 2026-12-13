package hu.mik.pte.prog5.etterem.service;

import hu.mik.pte.prog5.etterem.dto.DishDto;
import hu.mik.pte.prog5.etterem.dto.DishSaveDto;

import java.util.List;

public interface DishService {

    public List<DishDto> listAllDishes();
    public List<DishDto> listAvailableDishes();
    public List<DishDto> listAvailableDishesByCategory(Long categoryId);
    public DishDto loadDish(Long id);
    public DishDto createDish(DishSaveDto dto);
    public DishDto updateDish(Long id, DishSaveDto dto);
    public DishDto setDishAvailable(Long id, boolean available);
    public void deleteDish(Long id);
}
