package ru.kovalerov.application.services;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ru.kovalerov.application.models.Product;
import ru.kovalerov.application.models.Store;
import ru.kovalerov.application.repository.StoreRepository;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoreService {

    private final StoreRepository storeRepository;

    public List<Store> getSortedStores(String field, String direction) {
        // Валидация и защита от инъекций (разрешаем только известные поля)
        List<String> allowedFields = List.of("address", "name", "products");
        if (!allowedFields.contains(field)) {
            field = "name"; // дефолт
        }

        Sort.Direction sortDir = "DESC".equalsIgnoreCase(direction) ? Sort.Direction.DESC : Sort.Direction.ASC;
        Sort sort = Sort.by(sortDir, field);

        return storeRepository.findAll(sort);
    }

    public List<Store> getStoresByProductPrice(BigDecimal maxRetailPrice, String productName) {

        List<Store> stores = storeRepository.findAll().stream()
                .filter(store -> store.getProducts().stream()
                        .anyMatch(product ->
                                product.getName().equals(productName) &&
                                product.getRetailPrice().compareTo(maxRetailPrice) <= 0))
                .sorted(Comparator.comparing(Store::getName))
                .collect(Collectors.toList());

        return stores;
    }

    public List<Store> findStoresWithProductIdAndMaxPrice(Long productId, BigDecimal maxPrice) {

        return storeRepository.findStoresWithProductIdAndMaxPrice(productId, maxPrice);

    }
}
