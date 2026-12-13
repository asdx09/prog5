package hu.mik.pte.prog5.etterem.service;

import hu.mik.pte.prog5.etterem.dto.AllergenDto;
import hu.mik.pte.prog5.etterem.entity.Allergen;
import hu.mik.pte.prog5.etterem.repository.AllergenRepository;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AllergenServiceImpl implements AllergenService {

    private final AllergenRepository allergenRepository;
    private final ModelMapper modelMapper;

    public AllergenServiceImpl(AllergenRepository allergenRepository, ModelMapper modelMapper) {
        this.allergenRepository = allergenRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AllergenDto> findAll() {
        return allergenRepository.findAll().stream()
                .map(allergen -> modelMapper.map(allergen, AllergenDto.class))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AllergenDto findById(Long id) {
        return modelMapper.map(getAllergen(id), AllergenDto.class);
    }

    @Override
    public AllergenDto create(AllergenDto dto) {
        Allergen allergen = new Allergen();
        allergen.setName(dto.getName());
        return modelMapper.map(allergenRepository.save(allergen), AllergenDto.class);
    }

    @Override
    public void delete(Long id) {
        allergenRepository.delete(getAllergen(id));
    }

    private Allergen getAllergen(Long id) {
        return allergenRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Nincs ilyen allergén: " + id));
    }
}
