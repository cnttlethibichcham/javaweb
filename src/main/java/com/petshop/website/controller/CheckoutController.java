package com.petshop.website.controller;

import com.petshop.website.entity.CartItem;
import com.petshop.website.entity.Order;
import com.petshop.website.entity.OrderDetail;
import com.petshop.website.repository.OrderRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller; // Kiểm tra dòng này
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller // BẮT BUỘC PHẢI CÓ DÒNG NÀY
public class CheckoutController {

    @Autowired
    private OrderRepository orderRepository;

    @SuppressWarnings("unchecked")
    @GetMapping("/checkout")
    public String showCheckoutPage(HttpSession session, Model model) {
        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart";
        }

        double totalPrice = cart.values().stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();

        model.addAttribute("cartItems", cart.values());
        model.addAttribute("totalPrice", totalPrice);
        return "checkout";
    }

    @SuppressWarnings("unchecked")
    @PostMapping("/checkout/place-order") // Đảm bảo khớp với th:action trong HTML
    public String placeOrder(
            @RequestParam("receiverName") String name,
            @RequestParam("phoneNumber") String phone,
            @RequestParam("address") String address,
            @RequestParam(value = "note", required = false) String note,
            HttpSession session) {

        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            return "redirect:/";
        }

        Order order = new Order();
        order.setCustomerName(name);
        order.setCustomerPhone(phone);
        order.setCustomerAddress(address + (note != null && !note.isEmpty() ? " (Ghi chú: " + note + ")" : ""));
        order.setStatus("PENDING");

        List<OrderDetail> details = new ArrayList<>();
        double total = 0;
        for (CartItem item : cart.values()) {
            OrderDetail detail = new OrderDetail();
            detail.setProduct(item.getProduct());
            detail.setQuantity(item.getQuantity());
            detail.setPrice(item.getProduct().getPrice());
            detail.setOrder(order);
            details.add(detail);
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        order.setDetails(details);
        order.setTotalAmount(total);

        orderRepository.save(order);
        session.removeAttribute("cart");

        return "redirect:/checkout/success";
    }

    @GetMapping("/checkout/success")
    public String success() {
        return "checkout_success";
    }
}
