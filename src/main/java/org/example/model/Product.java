package org.example.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "product")
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Column(name = "price", nullable = true)
    private BigDecimal price;

    @Column(name = "initialize_date", updatable = false)
    private LocalDateTime initializeDate;

    @PrePersist
    protected void onCreate(){
        initializeDate = LocalDateTime.now();
    }




}
