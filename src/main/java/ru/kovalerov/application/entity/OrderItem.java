package ru.kovalerov.application.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal unitPrice;         // цена за единицу на момент покупки

    @Column(precision = 10, scale = 2)
    private BigDecimal discountPerUnit;   // скидка на единицу (если есть)

    // вычисляемое поле
//    public BigDecimal getSubtotal() {
//        return unitPrice
//                .subtract(discountPerUnit != null ? discountPerUnit : BigDecimal.ZERO)
//                .multiply(BigDecimal.valueOf(quantity));
//    }
}
