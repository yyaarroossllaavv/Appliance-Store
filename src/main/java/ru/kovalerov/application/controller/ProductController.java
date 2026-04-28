package ru.kovalerov.application.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.kovalerov.application.entity.Product;
import ru.kovalerov.application.service.ProductService;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("")
    public String mainPage(){

        return "products-page";

    }

    @GetMapping("/all")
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

    @GetMapping("/selection")
    public String SelectionPage () {

        return "selection_form";

    }

    @GetMapping("selection/result")
    public String showSelectedProducts (@RequestParam(name = "date", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate receiptDate, Model model) {

        List<Product> products = productService.getSelectedProducts(receiptDate);

        model.addAttribute("products", products);

        model.addAttribute("receiptDate", receiptDate);

        model.addAttribute(products);

        return "selected_products";

    }

    @GetMapping("/remove")
    public String removePage () {

        return "removing-form";

    }

    @DeleteMapping("/remove/result")
    public String deleteProductById(@RequestParam String supplierName, Model model) {
        try {
            productService.deleteProductBySupplier(supplierName);
            model.addAttribute("message", "Товары поставщика " + supplierName + " были успешно удалены.");
            model.addAttribute("success", true);
        } catch (Exception e) {
            model.addAttribute("message", "Поставщика \"" + supplierName + "\" не существует или удаление невозможно.");
            model.addAttribute("success", false);
        }
        return "remove-result";
    }

    @GetMapping("/count")
    public String countPage() {

        return "count-page";

    }

    @GetMapping("/count/result")
    public String countProductsByCompletedOrders(@RequestParam LocalDate from, @RequestParam LocalDate to, Model model) {

        model.addAttribute("totalCount", productService.countProductsByCompletedOrders(from, to));

        return "count-result";

    }

}
