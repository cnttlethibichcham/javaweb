package com.petshop.website.controller;

import com.petshop.website.entity.Product;
import com.petshop.website.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class MainController {

    @Autowired
    private ProductService productService;

    // Hiển thị trang chủ và tìm kiếm
    @GetMapping("/")
    public String showHomePage(Model model,
            @RequestParam(value = "keyword", required = false) String keyword) {
        List<Product> listProducts;
        if (keyword != null && !keyword.isEmpty()) {
            listProducts = productService.searchProducts(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            listProducts = productService.getAllProducts();
        }
        model.addAttribute("listProducts", listProducts);
        return "index";
    }

    // Xử lý xem chi tiết sản phẩm - HẾT LỖI 404 TẠI ĐÂY
    @GetMapping("/product/{id}")
    public String showProductDetail(@PathVariable("id") Long id, Model model) {
        Product product = productService.getProductById(id);
        if (product != null) {
            model.addAttribute("product", product);
            return "product_detail";
        }
        return "redirect:/";
    }
}
