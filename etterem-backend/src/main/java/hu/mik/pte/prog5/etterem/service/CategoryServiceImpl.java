package hu.mik.pte.prog5.etterem.service;

import hu.mik.pte.prog5.etterem.dto.CategoryDto;
import hu.mik.pte.prog5.etterem.dto.CategorySaveDto;
import hu.mik.pte.prog5.etterem.entity.Category;
import hu.mik.pte.prog5.etterem.repository.CategoryRepository;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDto> findAll() {
        return categoryRepository.findAll().stream()
                .map(category -> modelMapper.map(category, CategoryDto.class))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryDto findById(Long id) {
        return modelMapper.map(getCategory(id), CategoryDto.class);
    }

    @Override
    public CategoryDto create(CategorySaveDto dto) {
        Category category = new Category();
        category.setName(dto.getName());
        return modelMapper.map(categoryRepository.save(category), CategoryDto.class);
    }

    @Override
    public CategoryDto update(Long id, CategorySaveDto dto) {
        Category category = getCategory(id);
        category.setName(dto.getName());
        return modelMapper.map(categoryRepository.save(category), CategoryDto.class);
    }

    @Override
    public void delete(Long id) {
        categoryRepository.delete(getCategory(id));
    }

    private Category getCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Nincs ilyen kategória: " + id));
    }
}
