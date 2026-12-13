package hu.mik.pte.prog5.etterem.controller;

import hu.mik.pte.prog5.etterem.dto.AllergenDto;
import hu.mik.pte.prog5.etterem.service.AllergenService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/allergens")
public class AdminAllergenController {

    private final AllergenService allergenService;

    public AdminAllergenController(AllergenService allergenService) {
        this.allergenService = allergenService;
    }

    @GetMapping
    public List<AllergenDto> findAll() {
        return allergenService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AllergenDto create(@RequestBody AllergenDto dto) {
        return allergenService.create(dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        allergenService.delete(id);
    }
}
