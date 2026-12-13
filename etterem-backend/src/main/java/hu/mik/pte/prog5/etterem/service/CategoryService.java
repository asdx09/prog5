package hu.mik.pte.prog5.etterem.service;

import hu.mik.pte.prog5.etterem.dto.CategoryDto;
import hu.mik.pte.prog5.etterem.dto.CategorySaveDto;

import java.util.List;

public interface CategoryService {

    List<CategoryDto> findAll();
    CategoryDto findById(Long id);
    CategoryDto create(CategorySaveDto dto);
    CategoryDto update(Long id, CategorySaveDto dto);
    void delete(Long id);
}
