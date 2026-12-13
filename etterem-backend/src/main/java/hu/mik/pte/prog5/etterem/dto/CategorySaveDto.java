package hu.mik.pte.prog5.etterem.dto;

import jakarta.validation.constraints.NotBlank;

public class CategorySaveDto {

    @NotBlank
    private String name;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
