package com.petshop.website.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.petshop.website.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Hàm này giúp khách hàng xem lịch sử đơn bằng SĐT
    List<Order> findByCustomerPhone(String customerPhone);
}
