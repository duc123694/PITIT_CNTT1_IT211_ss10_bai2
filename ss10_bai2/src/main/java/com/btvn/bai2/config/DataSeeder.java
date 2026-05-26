package com.btvn.bai2.config;

import com.btvn.bai2.entity.User;
import com.btvn.bai2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) {

        if (userRepository.count() == 0) {

            User user1 = User.builder()
                    .username("son")
                    .email("son@gmail.com")
                    .build();

            User user2 = User.builder()
                    .username("nam")
                    .email("nam@gmail.com")
                    .build();

            User user3 = User.builder()
                    .username("linh")
                    .email("linh@gmail.com")
                    .build();

            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);

            System.out.println("Đã thêm 3 user mặc định");
        }
    }
}