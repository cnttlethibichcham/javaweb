package com.petshop.website.controller;

import com.petshop.website.entity.CartItem;
import com.petshop.website.entity.Product;
import com.petshop.website.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private ProductService productService;

    @GetMapping("/add/{id}")
    public String addToCart(@PathVariable("id") Long id, HttpSession session) {
        // Lấy giỏ hàng từ session (dùng Map để quản lý theo ID sản phẩm)
        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
        }

        Product product = productService.getProductById(id);
        if (product != null) {
            if (cart.containsKey(id)) {
                // Nếu pet đã có trong giỏ, tăng số lượng thêm 1
                CartItem item = cart.get(id);
                item.setQuantity(item.getQuantity() + 1);
            } else {
                // Nếu chưa có, thêm mới vào Map
                cart.put(id, new CartItem(product, 1));
            }
        }

        session.setAttribute("cart", cart);
        
        // ÉP BUỘC điều hướng thẳng vào trang giỏ hàng để xem kết quả
        return "redirect:/cart";
    }

    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
        }

        double totalPrice = cart.values().stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();

        // Truyền các biến khớp hoàn toàn với file cart.html của bạn
        model.addAttribute("cartItems", cart.values()); 
        model.addAttribute("totalPrice", totalPrice);
        return "cart";
    }

    @GetMapping("/remove/{id}")
    public String removeFromCart(@PathVariable("id") Long id, HttpSession session) {
        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute("cart");
        if (cart != null) {
            cart.remove(id);
            session.setAttribute("cart", cart);
        }
        return "redirect:/cart";
    }
}