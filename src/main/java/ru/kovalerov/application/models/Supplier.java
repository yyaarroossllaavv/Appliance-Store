package ru.kovalerov.application.models;


import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "suppliers")
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    private String contactPerson;

    private String phone;

    private String email;

    private String inn;           // ИНН

    @OneToMany(mappedBy = "supplier")
    private List<Product> products = new ArrayList<>();

}
