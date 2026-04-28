package ru.kovalerov.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.kovalerov.application.entity.Client;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}
