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

        Dish gulyas = dish("Gulyásleves", "Marhahúsos, csipetkével", 1890, levesek, "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/0f/Hungarian_goulash_soup.jpg/500px-Hungarian_goulash_soup.jpg", true, Set.of(a.get("Glutén"), a.get("Tojás"), a.get("Zeller")));
        Dish hideg = dish("Hideg meggyleves", "Tejszínes, fahéjas", 1490, levesek, "https://thumb.wikimedia.org/wikipedia/commons/thumb/f/fd/Sour_cherry_soup.jpg/500px-Sour_cherry_soup.jpg", true, Set.of(a.get("Tej")));
        Dish husleves = dish("Újházi tyúkhúsleves", "Cérnametélttel, zöldségekkel", 1690, levesek, "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d5/%C3%9Ajh%C3%A1zy-ty%C3%BAkh%C3%BAsleves_from_Gy%C5%91r.png/500px-%C3%9Ajh%C3%A1zy-ty%C3%BAkh%C3%BAsleves_from_Gy%C5%91r.png", true, Set.of(a.get("Glutén"), a.get("Tojás"), a.get("Zeller")));
        Dish porkolt = dish("Csirkepaprikás", "Galuskával, tejföllel", 3490, foetelek, "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/97/Csirkepaprik%C3%A1s.jpg/500px-Csirkepaprik%C3%A1s.jpg", true, Set.of(a.get("Glutén"), a.get("Tej"), a.get("Tojás")));
        Dish rantott = dish("Rántott sertésszelet", "Petrezselymes burgonyával", 3290, foetelek, "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/46/Pork_schnitzel.jpg/500px-Pork_schnitzel.jpg", true, Set.of(a.get("Glutén"), a.get("Tojás")));
        Dish hal = dish("Grillezett harcsa", "Párolt zöldségekkel, mustáros mártással", 4290, foetelek, "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7a/Plated_grilled_fish.jpg/500px-Plated_grilled_fish.jpg", true, Set.of(a.get("Hal"), a.get("Mustár")));
        Dish rizotto = dish("Gombás rizottó", "Vegetáriánus, parmezánnal", 2990, foetelek, "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/2c/Risotto_ai_funghi_porcini.JPG/500px-Risotto_ai_funghi_porcini.JPG", true, Set.of(a.get("Tej")));
        Dish palacsinta = dish("Gundel palacsinta", "Diós töltelékkel, csokoládéöntettel", 1790, desszertek, "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/22/Gundel_Palacsinta_at_Gundel.jpg/500px-Gundel_Palacsinta_at_Gundel.jpg", true, Set.of(a.get("Glutén"), a.get("Tej"), a.get("Tojás"), a.get("Dió")));
        Dish somloi = dish("Somlói galuska", "Házi készítésű", 1690, desszertek, "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/db/Soml%C3%B3i_galuska.jpg/500px-Soml%C3%B3i_galuska.jpg", false, Set.of(a.get("Glutén"), a.get("Tej"), a.get("Tojás"), a.get("Dió")));
        Dish limonade = dish("Házi limonádé", "0,5 l, citromos-mentás", 990, italok, "https://upload.wikimedia.org/wikipedia/commons/2/28/LemonadeJuly2006.JPG", true, Set.of());
        Dish kave = dish("Espresso", null, 590, italok, "https://thumb.wikimedia.org/wikipedia/commons/thumb/3/39/Cup_of_espresso_02.jpg/500px-Cup_of_espresso_02.jpg", true, Set.of());
        Dish tea = dish("Gyümölcstea", null, 690, italok, "https://thumb.wikimedia.org/wikipedia/commons/thumb/3/37/Nice_Cup_of_Tea.jpg/500px-Nice_Cup_of_Tea.jpg", true, Set.of());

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
