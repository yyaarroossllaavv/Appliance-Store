package ru.kovalerov.application.dto;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@RequiredArgsConstructor
@Data
public class ProductDto {

    private Long id;

    private String name;

    private String article;

    private BigDecimal purchasePrice;

    private Integer stockQuantity;

    public ProductDto(Long id, String name, String article, BigDecimal purchasePrice, Integer stockQuantity) {
    }
}
