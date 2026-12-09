package com.cs3809.cinema_events_booking.config;

import com.cs3809.cinema_events_booking.model.User;
import com.cs3809.cinema_events_booking.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSecurityInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // تشفير أي كلمات مرور نصية قديمة في القاعدة
            userRepository.findAll().forEach(user -> {
                String pwd = user.getPasswordHash();
                if (pwd != null && !pwd.startsWith("$2a$") && !pwd.startsWith("$2b$")) {
                    user.setPasswordHash(passwordEncoder.encode(pwd));
                    userRepository.save(user);
                }
            });

            // إنشاء حساب أدمن جاهز للدخول إذا لم يكن موجوداً
            if (userRepository.findByEmail("admin@cinema.com").isEmpty()) {
                User admin = new User();
                admin.setFullName("Admin User");
                admin.setEmail("admin@cinema.com");
                admin.setPasswordHash(passwordEncoder.encode("admin123"));
                admin.setRole("ADMIN");
                userRepository.save(admin);
            }
        };
    }
}