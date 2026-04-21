package ru.kovalerov.application.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kovalerov.application.models.Product;
import ru.kovalerov.application.services.ProductService;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("selection")
@RequiredArgsConstructor
public class SelectionController {

    private final ProductService productService;

    @GetMapping("/form")
    public String SelectionPage () {

        return "selection/selection_form";

    }

    @GetMapping()
    public String showSelectedProducts (@RequestParam(name = "date", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate receiptDate, Model model) {

        List<Product> products = productService.getSelectedProducts(receiptDate);

        model.addAttribute("products", products);

        model.addAttribute("receiptDate", receiptDate);

        model.addAttribute(products);

        return "selection/selected_products";

    }

}
