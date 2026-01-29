package com.petshop.website.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    private Double price;

    private String image; // Lưu đường dẫn hoặc tên file ảnh

    // Thiết lập mối quan hệ với bảng Category
    @ManyToOne
    @JoinColumn(name = "category_id") // Tên cột khóa ngoại trong bảng products
    private Category category;
}
