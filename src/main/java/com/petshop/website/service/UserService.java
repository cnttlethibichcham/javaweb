package com.petshop.website.service;

import com.petshop.website.entity.User;
import com.petshop.website.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 1. Logic Đăng ký tài khoản mới
    public void registerUser(User user) {
        // Mặc định người dùng mới đăng ký là khách hàng (USER)
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }
        userRepository.save(user);
    }

    // 2. Logic Kiểm tra Đăng nhập
    public User login(String username, String password) {
        User user = userRepository.findByUsername(username);

        // Kiểm tra xem user có tồn tại và mật khẩu có khớp không
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null; // Đăng nhập thất bại
    }

    // 3. Kiểm tra tên đăng nhập đã tồn tại chưa
    public boolean isUsernameExists(String username) {
        return userRepository.findByUsername(username) != null;
    }
}
