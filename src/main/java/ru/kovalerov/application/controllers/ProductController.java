package ru.kovalerov.application.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.kovalerov.application.dto.ProductDto;
import ru.kovalerov.application.dto.ProductSelectDto;
import ru.kovalerov.application.mapper.ProductMapper;
import ru.kovalerov.application.models.Product;
import ru.kovalerov.application.services.ProductService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    private final ProductMapper productMapper;

    @GetMapping("/sorted")
    public List<ProductDto> getAllProducts() {

        List<Product> products = productService.getAllProducts();

        return products.stream()
                .map(product -> productMapper.toDto(product))
                .collect(Collectors.toList());

    }

}
