package com.project.Ecommerce.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productName;
    private String productDescription;
    private Double productPrice;
    private Double productDiscount;
    private String imageUrl;
    private Double productSpecialPrice;
    private int productQuantity;


    @ManyToOne
    @JoinColumn(name="Category_Id")
    private Category category;
}
