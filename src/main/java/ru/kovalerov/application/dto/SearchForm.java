package ru.kovalerov.application.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SearchForm {

    private Long productId;

    private BigDecimal maxPrice;
}
