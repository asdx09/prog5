package hu.mik.pte.prog5.etterem.controller;

import hu.mik.pte.prog5.etterem.dto.DishDto;
import hu.mik.pte.prog5.etterem.dto.DishSaveDto;
import hu.mik.pte.prog5.etterem.service.DishService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/dishes")
public class AdminDishController {

    private final DishService dishService;

    public AdminDishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping
    public List<DishDto> findAll() {
        return dishService.listAllDishes();
    }

    @GetMapping("/{id}")
    public DishDto findById(@PathVariable Long id) {
        return dishService.loadDish(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DishDto create(@Valid @RequestBody DishSaveDto dto) {
        return dishService.createDish(dto);
    }

    @PutMapping("/{id}")
    public DishDto update(@PathVariable Long id, @Valid @RequestBody DishSaveDto dto) {
        return dishService.updateDish(id, dto);
    }

    @PatchMapping("/{id}/available")
    public DishDto setAvailable(@PathVariable Long id, @RequestParam boolean value) {
        return dishService.setDishAvailable(id, value);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        dishService.deleteDish(id);
    }
}
