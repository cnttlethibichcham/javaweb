package com.petshop.website.repository;

import com.petshop.website.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // 1. Tìm kiếm sản phẩm theo tên (Dùng Query Method của Spring Data JPA)
    List<Product> findByNameContaining(String keyword);

    // 2. Tìm kiếm sản phẩm theo khoảng giá (Dùng JPQL tùy chỉnh)
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :min AND :max")
    List<Product> searchByPriceRange(@Param("min") double min, @Param("max") double max);
}
