package hu.mik.pte.prog5.etterem.repository;

import hu.mik.pte.prog5.etterem.entity.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DishRepository extends JpaRepository<Dish,Long>{
    List<Dish> findByCategoryIdAndAvailableTrue(Long categoryId);
    List<Dish> findByAvailableTrue();
}
