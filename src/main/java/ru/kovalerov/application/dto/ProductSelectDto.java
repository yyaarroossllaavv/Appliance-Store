package ru.kovalerov.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductSelectDto {
    private Long id;
    private String name;
    private String article;

    @Override
    public String toString() {
        return id + " - " + name + (article != null ? " (" + article + ")" : "");
    }
}