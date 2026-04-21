package ru.kovalerov.application.dto;

import lombok.Data;

import java.math.BigDecimal;

// Обновлённый класс формы
@Data
public class SearchForm {
    private Long productId;         // id выбранного товара из select
    private BigDecimal maxPrice;
}
