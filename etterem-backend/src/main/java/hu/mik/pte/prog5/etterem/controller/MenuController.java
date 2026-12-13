package hu.mik.pte.prog5.etterem.controller;

import hu.mik.pte.prog5.etterem.dto.AllergenDto;
import hu.mik.pte.prog5.etterem.dto.CategoryDto;
import hu.mik.pte.prog5.etterem.dto.DailyMenuDto;
import hu.mik.pte.prog5.etterem.dto.DishDto;
import hu.mik.pte.prog5.etterem.service.AllergenService;
import hu.mik.pte.prog5.etterem.service.CategoryService;
import hu.mik.pte.prog5.etterem.service.DailyMenuService;
import hu.mik.pte.prog5.etterem.service.DishService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MenuController {

    private final CategoryService categoryService;
    private final AllergenService allergenService;
    private final DishService dishService;
    private final DailyMenuService dailyMenuService;

    public MenuController(CategoryService categoryService, AllergenService allergenService,
                          DishService dishService, DailyMenuService dailyMenuService) {
        this.categoryService = categoryService;
        this.allergenService = allergenService;
        this.dishService = dishService;
        this.dailyMenuService = dailyMenuService;
    }

    @GetMapping("/categories")
    public List<CategoryDto> getCategories() {
        return categoryService.findAll();
    }

    @GetMapping("/allergens")
    public List<AllergenDto> getAllergens() {
        return allergenService.findAll();
    }

    @GetMapping("/dishes")
    public List<DishDto> getAvailableDishes(@RequestParam(required = false) Long categoryId) {
        if (categoryId != null) {
            return dishService.listAvailableDishesByCategory(categoryId);
        }
        return dishService.listAvailableDishes();
    }

    @GetMapping("/dishes/{id}")
    public DishDto getDish(@PathVariable Long id) {
        return dishService.loadDish(id);
    }

    @GetMapping("/daily-menus/today")
    public DailyMenuDto getTodayMenu() {
        return dailyMenuService.findToday();
    }

    @GetMapping("/daily-menus")
    public DailyMenuDto getMenuByDate(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return dailyMenuService.findByDate(date);
    }
}
