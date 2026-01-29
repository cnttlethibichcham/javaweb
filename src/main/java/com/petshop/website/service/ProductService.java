package com.petshop.website.service;

import com.petshop.website.entity.Product;
import com.petshop.website.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // 1. Lấy tất cả sản phẩm (Dùng cho trang chủ và danh sách admin)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 2. Lấy chi tiết 1 sản phẩm (Dùng cho trang chi tiết và form sửa)
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    // 3. Lưu sản phẩm (Hàm này đang bị báo lỗi undefined - GIỜ ĐÃ CÓ)
    public void saveProduct(Product product) {
        productRepository.save(product);
    }

    // 4. Xóa sản phẩm (Hàm này đang bị báo lỗi undefined - GIỜ ĐÃ CÓ)
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // 5. Tìm kiếm sản phẩm (Dùng cho ô search trang chủ)
    public List<Product> searchProducts(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return productRepository.findByNameContaining(keyword);
        }
        return productRepository.findAll();
    }
}
