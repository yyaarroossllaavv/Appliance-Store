package ru.kovalerov.application.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.kovalerov.application.entity.Product;
import ru.kovalerov.application.entity.Supplier;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findAll(Sort Sort);  // базовый метод, используй Sort.by("name").ascending()

    @Query("SELECT p FROM Product p ORDER BY p.retailPrice ASC")
    List<Product> findAllSortedByPriceAsc();

    @Transactional
    void deleteBySupplier(Supplier supplier);

    List<Product> findBySupplier(Supplier supplier);

    @Query(value = """
        SELECT COALESCE(SUM(oi.quantity), 0)
        FROM products p
        JOIN order_items oi ON p.id = oi.product_id
        JOIN orders o ON o.id = oi.order_id
        WHERE o.created_at BETWEEN :startDate AND :endDate
          AND o.completed_at BETWEEN :startDate AND :endDate
        """, nativeQuery = true)
    Integer countProductsByCompletedOrders(@Param("startDate") LocalDateTime startDate,
                                           @Param("endDate") LocalDateTime endDate);

    @Query()
    default List<Product> findProductsByCompletedOrders() {
        return findAllSortedByPriceAsc(); //TODO
    }

}
