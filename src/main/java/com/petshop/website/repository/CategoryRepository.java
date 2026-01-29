package com.petshop.website.repository;

import com.petshop.website.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // JpaRepository đã cung cấp sẵn các hàm:
    // findAll(), findById(), save(), deleteById()
}
