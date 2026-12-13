package hu.mik.pte.prog5.etterem.service;

import hu.mik.pte.prog5.etterem.dto.AllergenDto;

import java.util.List;

public interface AllergenService {

    List<AllergenDto> findAll();
    AllergenDto findById(Long id);
    AllergenDto create(AllergenDto dto);
    void delete(Long id);
}
