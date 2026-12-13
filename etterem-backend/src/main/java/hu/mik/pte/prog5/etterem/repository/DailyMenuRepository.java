package hu.mik.pte.prog5.etterem.repository;

import hu.mik.pte.prog5.etterem.entity.DailyMenu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DailyMenuRepository extends JpaRepository<DailyMenu,Long> {
    Optional<DailyMenu> findByDate(LocalDate date);
    List<DailyMenu> findByDateBetweenOrderByDateAsc(LocalDate from, LocalDate to);
}
