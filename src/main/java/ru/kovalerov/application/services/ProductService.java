package ru.kovalerov.application.services;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ru.kovalerov.application.dto.ProductDto;
import ru.kovalerov.application.dto.ProductSelectDto;
import ru.kovalerov.application.mapper.ProductMapper;
import ru.kovalerov.application.models.Product;
import ru.kovalerov.application.repository.ProductRepository;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getSortedProducts(String field, String direction) {

        List<String> allowed = List.of("name", "retailPrice", "purchasePrice", "stockQuantity", "receiptDate", "article");
        if (!allowed.contains(field)) {
            field = "name";
        }

        Sort.Direction dir = "DESC".equalsIgnoreCase(direction) ? Sort.Direction.DESC : Sort.Direction.ASC;
        Sort sort = Sort.by(dir, field);

        return productRepository.findAll(sort);
    }

    public List<Product> getAllProducts() {

        return productRepository.findAll();

    }

    public List<Product> getSelectedProducts(LocalDate date) {

        return productRepository.findAll().stream()
                .filter(p -> p.getReceiptDate().equals(date))
                .collect(Collectors.toList());

    }

    // Получаем все товары для выпадающего списка (можно добавить фильтр stockQuantity > 0)
    public List<ProductSelectDto> getAllProductsForSelect() {
        return productRepository.findAll().stream()
                .map(p -> new ProductSelectDto(
                        p.getId(),
                        p.getName(),
                        p.getArticle()
                ))
                .sorted(Comparator.comparing(ProductSelectDto::getName))  // сортируем по имени
                .toList();
    }
}
