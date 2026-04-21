package ru.kovalerov.application.models;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(unique = true)
    private String article;         // артикул

    @Column(precision = 10, scale = 2)
    private BigDecimal purchasePrice;   // закупочная цена

    @Column(precision = 10, scale = 2)
    private BigDecimal retailPrice;     // розничная цена

    private Integer stockQuantity;      // общее количество на всех складах/магазинах

    @Column(name = "receipt_date")
    private LocalDate receiptDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    @ManyToMany(mappedBy = "products")
    private List<Store> stores = new ArrayList<>();

}
