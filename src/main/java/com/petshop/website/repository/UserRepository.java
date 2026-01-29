package com.petshop.website.repository;

import com.petshop.website.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Tìm kiếm người dùng theo tên đăng nhập (Dùng cho logic Login)
    User findByUsername(String username);

    // Kiểm tra xem email đã tồn tại chưa (Dùng cho logic Register)
    boolean existsByEmail(String email);
}
