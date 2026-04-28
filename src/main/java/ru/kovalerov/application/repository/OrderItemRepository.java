package ru.kovalerov.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.kovalerov.application.entity.Order;

@Repository
public interface OrderItemRepository extends JpaRepository<Order, Long> {
}
