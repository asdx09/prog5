package hu.mik.pte.prog5.etterem.service;

import hu.mik.pte.prog5.etterem.dto.DailyMenuDto;
import hu.mik.pte.prog5.etterem.dto.DailyMenuSaveDto;

import java.time.LocalDate;
import java.util.List;

public interface DailyMenuService {

    DailyMenuDto findToday();
    DailyMenuDto findByDate(LocalDate date);
    List<DailyMenuDto> findBetween(LocalDate from, LocalDate to);
    DailyMenuDto findById(Long id);
    DailyMenuDto create(DailyMenuSaveDto dto);
    DailyMenuDto update(Long id, DailyMenuSaveDto dto);
    void delete(Long id);
}
