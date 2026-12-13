package hu.mik.pte.prog5.etterem.config;

import hu.mik.pte.prog5.etterem.dto.DishDto;
import hu.mik.pte.prog5.etterem.entity.Dish;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    public ModelMapper modelMapper()
    {
        ModelMapper mm = new ModelMapper();
        mm.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setSkipNullEnabled(true);

        mm.typeMap(Dish.class, DishDto.class).addMappings(mapper -> {
            mapper.map(src -> src.getCategory().getId(), DishDto::setCategoryId);
            mapper.map(src -> src.getCategory().getName(), DishDto::setCategoryName);
        });

        return mm;
    }



}
