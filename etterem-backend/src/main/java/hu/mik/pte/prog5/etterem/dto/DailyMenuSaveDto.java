package hu.mik.pte.prog5.etterem.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class DailyMenuSaveDto {

    @NotNull
    private LocalDate date;

    @Positive
    private BigDecimal price;

    @NotEmpty
    private Set<Long> dishIds = new HashSet<>();


    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Set<Long> getDishIds() {
        return dishIds;
    }

    public void setDishIds(Set<Long> dishIds) {
        this.dishIds = dishIds;
    }
}
