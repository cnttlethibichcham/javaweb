// package com.petshop.website.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestMapping;

// import com.petshop.website.repository.OrderRepository;

// import jakarta.servlet.http.HttpSession;

// @Controller
// @RequestMapping("/admin/orders") // Đảm bảo có dấu gạch chéo ở đầu
// public class AdminOrderController {

//     @Autowired
//     private OrderRepository orderRepository;

//     @GetMapping("") // Để trống hoặc dùng "/"
//     public String listOrders(HttpSession session, Model model) {
//         // Tạm thời comment đoạn check Admin để test xem có vào được trang không
//         // if (!isAdmin(session)) return "redirect:/login"; 

//         model.addAttribute("orders", orderRepository.findAll());
//         return "admin/order_list";
//     }
// }
