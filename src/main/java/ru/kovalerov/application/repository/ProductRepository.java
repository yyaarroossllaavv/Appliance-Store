package ru.kovalerov.application.repository;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.kovalerov.application.models.Product;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Сортировка по имени товара (ASC/DESC)
    List<Product> findAll(Sort Sort);  // базовый метод, используй Sort.by("name").ascending()

    // Пример: товары, отсортированные по цене (retailPrice)
    @Query("SELECT p FROM Product p ORDER BY p.retailPrice ASC")
    List<Product> findAllSortedByPriceAsc();

//    @Query("select p from Product p where p.receiptDate = date")
//    List<Product> findProductsByDate(LocalDate date);

}
