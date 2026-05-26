package com.btvn.bai2.service;

import com.btvn.bai2.dto.CreateOrderRequest;
import com.btvn.bai2.entity.Order;
import com.btvn.bai2.entity.User;
import com.btvn.bai2.repository.OrderRepository;
import com.btvn.bai2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order createOrder(CreateOrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy user id={}", request.getUserId());
                    return new RuntimeException("User không tồn tại");
                });

        Order order = Order.builder()
                .user(user)
                .totalAmount(request.getTotalAmount())
                .status("PENDING")
                .build();

        log.info("Tạo order thành công cho userId={}", user.getId());

        return orderRepository.save(order);
    }
}
