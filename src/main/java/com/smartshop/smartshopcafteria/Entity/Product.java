package com.smartshop.smartshopcafteria.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Products")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name not filled")
    @Column(unique = false, nullable = false)
    private String productName;

    @NotNull(message = "Please fill product price")
    @Column(unique = false, nullable = false)
    private Double productPrice;

    @NotNull(message = "Please fill product Quantity/kias/idadi")
    @Column(unique = false, nullable = false)
    private Integer productQuantity;

}
