package ru.kovalerov.application.mapper;

import org.springframework.stereotype.Component;
import ru.kovalerov.application.dto.ProductDto;
import ru.kovalerov.application.entity.Product;

@Component
public class ProductMapper {

    public ProductDto toDto(Product product) {

        ProductDto dto = new ProductDto();

        dto.setId(product.getId());

        dto.setName(product.getName());

        dto.setArticle(product.getArticle());

        dto.setPurchasePrice(product.getPurchasePrice());

        dto.setStockQuantity(product.getStockQuantity());

        return dto;

    }

}
