package hu.mik.pte.prog5.etterem.repository;

import hu.mik.pte.prog5.etterem.entity.Allergen;
import hu.mik.pte.prog5.etterem.entity.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AllergenRepository extends JpaRepository<Allergen,Long> {
}
