package hu.mik.pte.prog5.etterem.controller;

import hu.mik.pte.prog5.etterem.dto.DailyMenuDto;
import hu.mik.pte.prog5.etterem.dto.DailyMenuSaveDto;
import hu.mik.pte.prog5.etterem.service.DailyMenuService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin/daily-menus")
public class AdminDailyMenuController {

    private final DailyMenuService dailyMenuService;

    public AdminDailyMenuController(DailyMenuService dailyMenuService) {
        this.dailyMenuService = dailyMenuService;
    }

    @GetMapping
    public List<DailyMenuDto> findBetween(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
                                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return dailyMenuService.findBetween(from, to);
    }

    @GetMapping("/{id}")
    public DailyMenuDto findById(@PathVariable Long id) {
        return dailyMenuService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DailyMenuDto create(@Valid @RequestBody DailyMenuSaveDto dto) {
        return dailyMenuService.create(dto);
    }

    @PutMapping("/{id}")
    public DailyMenuDto update(@PathVariable Long id, @Valid @RequestBody DailyMenuSaveDto dto) {
        return dailyMenuService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        dailyMenuService.delete(id);
    }
}
