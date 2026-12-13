package hu.mik.pte.prog5.etterem.service;

import hu.mik.pte.prog5.etterem.dto.DailyMenuDto;
import hu.mik.pte.prog5.etterem.dto.DailyMenuSaveDto;
import hu.mik.pte.prog5.etterem.entity.DailyMenu;
import hu.mik.pte.prog5.etterem.entity.Dish;
import hu.mik.pte.prog5.etterem.exception.ConflictException;
import hu.mik.pte.prog5.etterem.repository.DailyMenuRepository;
import hu.mik.pte.prog5.etterem.repository.DishRepository;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class DailyMenuServiceImpl implements DailyMenuService {

    private final DailyMenuRepository dailyMenuRepository;
    private final DishRepository dishRepository;
    private final ModelMapper modelMapper;

    public DailyMenuServiceImpl(DailyMenuRepository dailyMenuRepository, DishRepository dishRepository,
                                ModelMapper modelMapper) {
        this.dailyMenuRepository = dailyMenuRepository;
        this.dishRepository = dishRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public DailyMenuDto findToday() {
        return findByDate(LocalDate.now());
    }

    @Override
    @Transactional(readOnly = true)
    public DailyMenuDto findByDate(LocalDate date) {
        DailyMenu menu = dailyMenuRepository.findByDate(date)
                .orElseThrow(() -> new EntityNotFoundException("Nincs menü erre a napra: " + date));
        return modelMapper.map(menu, DailyMenuDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DailyMenuDto> findBetween(LocalDate from, LocalDate to) {
        return dailyMenuRepository.findByDateBetweenOrderByDateAsc(from, to).stream()
                .map(menu -> modelMapper.map(menu, DailyMenuDto.class))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DailyMenuDto findById(Long id) {
        return modelMapper.map(getMenu(id), DailyMenuDto.class);
    }

    @Override
    public DailyMenuDto create(DailyMenuSaveDto dto) {
        DailyMenu menu = new DailyMenu();
        fillMenu(menu, dto);
        return modelMapper.map(dailyMenuRepository.save(menu), DailyMenuDto.class);
    }

    @Override
    public DailyMenuDto update(Long id, DailyMenuSaveDto dto) {
        DailyMenu menu = getMenu(id);
        fillMenu(menu, dto);
        return modelMapper.map(dailyMenuRepository.save(menu), DailyMenuDto.class);
    }

    @Override
    public void delete(Long id) {
        dailyMenuRepository.delete(getMenu(id));
    }

    private void fillMenu(DailyMenu menu, DailyMenuSaveDto dto) {
        dailyMenuRepository.findByDate(dto.getDate())
                .filter(existing -> !existing.getId().equals(menu.getId()))
                .ifPresent(existing -> {
                    throw new ConflictException("Erre a napra már van napi menü: " + dto.getDate());
                });
        menu.setDate(dto.getDate());
        menu.setPrice(dto.getPrice());

        Set<Dish> dishes = new HashSet<>();
        for (Long dishId : dto.getDishIds()) {
            dishes.add(dishRepository.findById(dishId)
                    .orElseThrow(() -> new EntityNotFoundException("Nincs ilyen étel: " + dishId)));
        }
        menu.setDishes(dishes);
    }

    private DailyMenu getMenu(Long id) {
        return dailyMenuRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Nincs ilyen menü: " + id));
    }
}
