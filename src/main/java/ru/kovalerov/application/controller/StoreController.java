package ru.kovalerov.application.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kovalerov.application.entity.Store;
import ru.kovalerov.application.service.ProductService;
import ru.kovalerov.application.service.StoreService;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/stores")
public class StoreController {

    private final StoreService storeService;

    private final ProductService productService;

    public StoreController(StoreService storeService, ProductService productService) {
        this.storeService = storeService;
        this.productService = productService;
    }

    @GetMapping("")
    public String showMainPage(){

        return "stores-page";

    }

    @GetMapping("/all")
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

    @GetMapping("/by-price")
    public String showStoresByProductPrice(@RequestParam(required = false, defaultValue = "100000") BigDecimal maxRetailPrice,
                                           @RequestParam(required = false, defaultValue = "Ноутбук Lenovo IdeaPad 5") String productName,
                                           @RequestParam(required = false, defaultValue = "ASC") String direction,
                                           Model model) {

        List<Store> stores = storeService.getStoresByProductPrice(maxRetailPrice, productName);

        model.addAttribute("productNames", productService.getAllProducts());
        model.addAttribute("selectedMaxPrice", maxRetailPrice);
        model.addAttribute("selectedProduct", productName);
        model.addAttribute("stores", stores);

        return "stores-by-price";
    }

}
