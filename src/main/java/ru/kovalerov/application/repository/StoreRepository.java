package ru.kovalerov.application.repository;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.kovalerov.application.entity.Store;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface StoreRepository extends JpaRepository<Store, Long> {

    // Сортировка по имени товара (ASC/DESC)
    List<Store> findAll(Sort sort);  // базовый метод, используй Sort.by("name").ascending()

    List<Store> findAll();

//    @Query("SELECT DISTINCT s FROM Store s " +
//            "JOIN s.products p " +
//            "WHERE p.id = :productId " +
//            "AND p.retailPrice <= :maxPrice")
//    List<Store> findStoresWithProductIdAndMaxPrice(
//            @Param("productId") Long productId,
//            @Param("maxPrice") BigDecimal maxPrice);

//    @Query("SELECT DISTINCT s FROM Store s " +
//            "JOIN FETCH s.products p " +           // ← JOIN FETCH — принудительно загружает коллекцию
//            "WHERE p.id = :productId " +
//            "AND p.retailPrice <= :maxPrice")
//    List<Store> findStoresWithProductIdAndMaxPrice(
//            @Param("productId") Long productId,
//            @Param("maxPrice") BigDecimal maxPrice);

}
