package hu.mik.pte.prog5.etterem.repository;

import hu.mik.pte.prog5.etterem.entity.Category;
import hu.mik.pte.prog5.etterem.entity.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
}
