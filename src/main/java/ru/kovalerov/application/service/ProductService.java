package ru.kovalerov.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ru.kovalerov.application.entity.Product;
import ru.kovalerov.application.entity.Supplier;
import ru.kovalerov.application.repository.ProductRepository;
import ru.kovalerov.application.repository.SupplierRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    private final SupplierRepository supplierRepository;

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

    public void deleteProductBySupplier(String supplierName) throws Exception {


        Supplier supplier = supplierRepository.getSupplierByName(supplierName);

        if (supplier == null) {
            throw new Exception();
        }

        List<Product> products = productRepository.findBySupplier(supplier);

        for (Product product : products) {
            product.getStores().clear(); // удаляет из store_product
        }

        productRepository.deleteBySupplier(supplier);

    }

    public Integer countProductsByCompletedOrders(LocalDate from, LocalDate to) {

        LocalDateTime startDateTime = from.atStartOfDay();
        LocalDateTime endDateTime   = to.atTime(23, 59, 59);

        return productRepository.countProductsByCompletedOrders(startDateTime, endDateTime);

    }

}
