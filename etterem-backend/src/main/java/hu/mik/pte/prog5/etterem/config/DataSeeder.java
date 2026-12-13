package hu.mik.pte.prog5.etterem.config;

import hu.mik.pte.prog5.etterem.entity.Allergen;
import hu.mik.pte.prog5.etterem.entity.Category;
import hu.mik.pte.prog5.etterem.entity.DailyMenu;
import hu.mik.pte.prog5.etterem.entity.Dish;
import hu.mik.pte.prog5.etterem.repository.AllergenRepository;
import hu.mik.pte.prog5.etterem.repository.CategoryRepository;
import hu.mik.pte.prog5.etterem.repository.DailyMenuRepository;
import hu.mik.pte.prog5.etterem.repository.DishRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;


@Component
@ConditionalOnProperty(prefix = "app.seed", name = "enabled", havingValue = "true")
public class DataSeeder implements CommandLineRunner {

    //AI GENERATED--------------------

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final AllergenRepository allergenRepository;
    private final CategoryRepository categoryRepository;
    private final DishRepository dishRepository;
    private final DailyMenuRepository dailyMenuRepository;

    public DataSeeder(AllergenRepository allergenRepository,
                      CategoryRepository categoryRepository,
                      DishRepository dishRepository,
                      DailyMenuRepository dailyMenuRepository) {
        this.allergenRepository = allergenRepository;
        this.categoryRepository = categoryRepository;
        this.dishRepository = dishRepository;
        this.dailyMenuRepository = dailyMenuRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (categoryRepository.count() > 0) {
            log.info("Teszt adatok: az adatbázis nem üres, kihagyva.");
            return;
        }

        Map<String, Allergen> a = new HashMap<>();
        for (String name : List.of("Glutén", "Tej", "Tojás", "Zeller", "Mustár", "Dió", "Hal", "Szója")) {
            Allergen allergen = new Allergen();
            allergen.setName(name);
            a.put(name, allergenRepository.save(allergen));
        }

        Category levesek = category("Levesek");
        Category foetelek = category("Főételek");
        Category desszertek = category("Desszertek");
        Category italok = category("Italok");

        Dish gulyas = dish("Gulyásleves", "Marhahúsos, csipetkével", 1890, levesek, "https://images.unsplash.com/photo-1534939561126-855b8675edd7?w=800&q=80&auto=format&fit=crop", true, Set.of(a.get("Glutén"), a.get("Tojás"), a.get("Zeller")));
        Dish hideg = dish("Hideg meggyleves", "Tejszínes, fahéjas", 1490, levesek, "https://images.unsplash.com/photo-1621608953630-00d9eb860392?w=800&q=80&auto=format&fit=crop", true, Set.of(a.get("Tej")));
        Dish husleves = dish("Újházi tyúkhúsleves", "Cérnametélttel, zöldségekkel", 1690, levesek, "https://images.unsplash.com/photo-1612966948332-81d747414a8f?w=800&q=80&auto=format&fit=crop", true, Set.of(a.get("Glutén"), a.get("Tojás"), a.get("Zeller")));
        Dish porkolt = dish("Csirkepaprikás", "Galuskával, tejföllel", 3490, foetelek, "https://images.unsplash.com/photo-1624793936603-c68449688e6f?w=800&q=80&auto=format&fit=crop", true, Set.of(a.get("Glutén"), a.get("Tej"), a.get("Tojás")));
        Dish rantott = dish("Rántott sertésszelet", "Petrezselymes burgonyával", 3290, foetelek, "https://images.unsplash.com/photo-1599921841143-819065a55cc6?w=800&q=80&auto=format&fit=crop", true, Set.of(a.get("Glutén"), a.get("Tojás")));
        Dish hal = dish("Grillezett harcsa", "Párolt zöldségekkel, mustáros mártással", 4290, foetelek, "https://images.unsplash.com/photo-1792460238254-692ed9bbceac?w=800&q=80&auto=format&fit=crop", true, Set.of(a.get("Hal"), a.get("Mustár")));
        Dish rizotto = dish("Gombás rizottó", "Vegetáriánus, parmezánnal", 2990, foetelek, "https://images.unsplash.com/photo-1572424075298-e17403e6f3bf?w=800&q=80&auto=format&fit=crop", true, Set.of(a.get("Tej")));
        Dish palacsinta = dish("Gundel palacsinta", "Diós töltelékkel, csokoládéöntettel", 1790, desszertek, "https://images.unsplash.com/photo-1649873034148-7f06e5dafbd1?w=800&q=80&auto=format&fit=crop", true, Set.of(a.get("Glutén"), a.get("Tej"), a.get("Tojás"), a.get("Dió")));
        Dish somloi = dish("Somlói galuska", "Házi készítésű", 1690, desszertek, "https://images.unsplash.com/photo-1648864885356-974990eef718?w=800&q=80&auto=format&fit=crop", false, Set.of(a.get("Glutén"), a.get("Tej"), a.get("Tojás"), a.get("Dió")));
        Dish limonade = dish("Házi limonádé", "0,5 l, citromos-mentás", 990, italok, "https://images.unsplash.com/photo-1507281549113-040fcfef650e?w=800&q=80&auto=format&fit=crop", true, Set.of());
        Dish kave = dish("Espresso", null, 590, italok, "https://images.unsplash.com/photo-1579992357154-faf4bde95b3d?w=800&q=80&auto=format&fit=crop", true, Set.of());
        Dish tea = dish("Gyümölcstea", null, 690, italok, "https://images.unsplash.com/photo-1669846840815-eac9fa239eb0?w=800&q=80&auto=format&fit=crop", true, Set.of());

        List<List<Dish>> rotation = List.of(
                List.of(gulyas, porkolt, palacsinta),
                List.of(husleves, rantott, somloi),
                List.of(hideg, rizotto, palacsinta),
                List.of(gulyas, hal, somloi),
                List.of(husleves, porkolt, palacsinta)
        );
        LocalDate today = LocalDate.now();
        for (int i = 0; i < 7; i++) {
            DailyMenu menu = new DailyMenu();
            menu.setDate(today.plusDays(i));
            menu.setPrice(BigDecimal.valueOf(2990));
            menu.setDishes(new java.util.HashSet<>(rotation.get(i % rotation.size())));
            dailyMenuRepository.save(menu);
        }

        log.info("Teszt adatok betöltve: {} allergén, {} kategória, {} étel, {} napi menü.",
                allergenRepository.count(), categoryRepository.count(),
                dishRepository.count(), dailyMenuRepository.count());
    }

    private Category category(String name) {
        Category c = new Category();
        c.setName(name);
        return categoryRepository.save(c);
    }

    private Dish dish(String name, String description, int price, Category category,
                      String imageUrl, boolean available, Set<Allergen> allergens) {
        Dish d = new Dish();
        d.setName(name);
        d.setDescription(description);
        d.setPrice(BigDecimal.valueOf(price));
        d.setCategory(category);
        d.setImageUrl(imageUrl);
        d.setAvailable(available);
        d.setAllergens(new java.util.HashSet<>(allergens));
        return dishRepository.save(d);
    }
}
