package hu.mik.pte.prog5.etterem.service;

import hu.mik.pte.prog5.etterem.dto.DishDto;
import hu.mik.pte.prog5.etterem.dto.DishSaveDto;
import hu.mik.pte.prog5.etterem.entity.Allergen;
import hu.mik.pte.prog5.etterem.entity.Category;
import hu.mik.pte.prog5.etterem.entity.Dish;
import hu.mik.pte.prog5.etterem.repository.AllergenRepository;
import hu.mik.pte.prog5.etterem.repository.CategoryRepository;
import hu.mik.pte.prog5.etterem.repository.DishRepository;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class DishServiceImpl implements DishService {

    private final DishRepository dishRepository;
    private final CategoryRepository categoryRepository;
    private final AllergenRepository allergenRepository;
    private final ModelMapper modelMapper;

    public DishServiceImpl(DishRepository dishRepository, CategoryRepository categoryRepository,
                           AllergenRepository allergenRepository, ModelMapper modelMapper) {
        this.dishRepository = dishRepository;
        this.categoryRepository = categoryRepository;
        this.allergenRepository = allergenRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DishDto> listAllDishes() {
        return toDtoList(dishRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DishDto> listAvailableDishes() {
        return toDtoList(dishRepository.findByAvailableTrue());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DishDto> listAvailableDishesByCategory(Long categoryId) {
        return toDtoList(dishRepository.findByCategoryIdAndAvailableTrue(categoryId));
    }

    @Override
    @Transactional(readOnly = true)
    public DishDto loadDish(Long id) {
        return modelMapper.map(getDish(id), DishDto.class);
    }

    @Override
    public DishDto createDish(DishSaveDto dto) {
        Dish dish = new Dish();
        fillDish(dish, dto);
        return modelMapper.map(dishRepository.save(dish), DishDto.class);
    }

    @Override
    public DishDto updateDish(Long id, DishSaveDto dto) {
        Dish dish = getDish(id);
        fillDish(dish, dto);
        return modelMapper.map(dishRepository.save(dish), DishDto.class);
    }

    @Override
    public DishDto setDishAvailable(Long id, boolean available) {
        Dish dish = getDish(id);
        dish.setAvailable(available);
        return modelMapper.map(dishRepository.save(dish), DishDto.class);
    }

    @Override
    public void deleteDish(Long id) {
        dishRepository.delete(getDish(id));
    }

    private void fillDish(Dish dish, DishSaveDto dto) {
        dish.setName(dto.getName());
        dish.setDescription(dto.getDescription());
        dish.setPrice(dto.getPrice());
        dish.setImageUrl(dto.getImageUrl());
        dish.setAvailable(dto.isAvailable());

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException("Nincs ilyen kategória: " + dto.getCategoryId()));
        dish.setCategory(category);

        Set<Allergen> allergens = new HashSet<>();
        if (dto.getAllergenIds() != null) {
            for (Long allergenId : dto.getAllergenIds()) {
                allergens.add(allergenRepository.findById(allergenId)
                        .orElseThrow(() -> new EntityNotFoundException("Nincs ilyen allergén: " + allergenId)));
            }
        }
        dish.setAllergens(allergens);
    }

    private Dish getDish(Long id) {
        return dishRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Nincs ilyen étel: " + id));
    }

    private List<DishDto> toDtoList(List<Dish> dishes) {
        return dishes.stream()
                .map(dish -> modelMapper.map(dish, DishDto.class))
                .toList();
    }
}
