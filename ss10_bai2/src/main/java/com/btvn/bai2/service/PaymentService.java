package com.btvn.bai2.service;

import com.btvn.bai2.dto.PaymentRequest;
import com.btvn.bai2.entity.Order;
import com.btvn.bai2.entity.UserAccount;
import com.btvn.bai2.repository.OrderRepository;
import com.btvn.bai2.repository.UserAccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    @Transactional
    public String pay(PaymentRequest request) {

        try {

            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy order id={}", request.getOrderId());
                        return new RuntimeException("Order không tồn tại");
                    });

            if (!order.getUser().getId().equals(request.getUserId())) {
                log.warn("User {} không sở hữu order {}",
                        request.getUserId(),
                        request.getOrderId());

                return "Order không thuộc user";
            }

            if ("PAID".equals(order.getStatus())) {
                log.warn("Order {} đã thanh toán rồi", order.getId());
                return "Order đã PAID";
            }

            UserAccount account = accountRepository.findByUserId(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy account của userId={}",
                                request.getUserId());

                        return new RuntimeException("Account không tồn tại");
                    });

            if (account.getBalance() < request.getAmount()) {
                log.warn("User {} không đủ tiền", request.getUserId());
                return "Không đủ số dư";
            }

            // GIẢ LẬP LỖI DB
            if (request.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            // Trừ tiền
            account.setBalance(account.getBalance() - request.getAmount());

            // Cập nhật order
            order.setStatus("PAID");

            accountRepository.save(account);
            orderRepository.save(order);

            log.info("Thanh toán thành công orderId={}, userId={}",
                    order.getId(),
                    request.getUserId());

            return "Thanh toán thành công";

        } catch (Exception e) {

            log.error("Lỗi hệ thống khi thanh toán", e);

            throw e;
        }
    }
}
