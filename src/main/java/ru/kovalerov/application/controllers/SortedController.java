package ru.kovalerov.application.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kovalerov.application.models.Product;
import ru.kovalerov.application.models.Store;
import ru.kovalerov.application.services.ProductService;
import ru.kovalerov.application.services.StoreService;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("sorted")
@RequiredArgsConstructor
public class SortedController {

    private final ProductService productService;

    private final StoreService storeService;

    @GetMapping("/products")
    public String showSortedProducts(
            @RequestParam(required = false, defaultValue = "name") String field,
            @RequestParam(required = false, defaultValue = "ASC") String direction,
            Model model) {

        List<Product> products = productService.getSortedProducts(field, direction);

        model.addAttribute("products", products);
        model.addAttribute("currentField", field);
        model.addAttribute("currentDirection", direction);
        model.addAttribute("fields", List.of("name", "retailPrice", "purchasePrice", "stockQuantity", "receiptDate", "article"));

        return "sorted_products";
    }

    @GetMapping("/stores")
    public String showSortedStores(
            @RequestParam(required = false, defaultValue = "name") String field,
            @RequestParam(required = false, defaultValue = "ASC") String direction,
            Model model) {

        List<Store> stores = storeService.getSortedStores(field, direction);

        model.addAttribute("stores", stores);
        model.addAttribute("currentField", field);
        model.addAttribute("currentDirection", direction);
        model.addAttribute("fields", List.of("name", "address", "products"));

        return "sorted_stores";
    }

    @GetMapping("/stores-by-price")
    public String showStoresByProductPrice(@RequestParam(required = false, defaultValue = "1000") BigDecimal maxRetailPrice,
                                           @RequestParam(required = false, defaultValue = "Ноутбук Lenovo IdeaPad 5") String productName,
                                           Model model) {

        List<Store> stores = storeService.getStoresByProductPrice(maxRetailPrice, productName);

        model.addAttribute("productNames", productService.getAllProducts());
        model.addAttribute("selectedMaxPrice", maxRetailPrice);
        model.addAttribute("selectedProduct", productName);
        model.addAttribute("stores", stores);

        return "stores-by-price";
    }


}
