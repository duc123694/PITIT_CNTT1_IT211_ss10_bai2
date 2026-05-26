package com.btvn.bai2.service;

import com.btvn.bai2.dto.CreateAccountRequest;
import com.btvn.bai2.entity.User;
import com.btvn.bai2.entity.UserAccount;
import com.btvn.bai2.repository.UserAccountRepository;
import com.btvn.bai2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    public UserAccount createAccount(CreateAccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy user id={}", request.getUserId());
                    return new RuntimeException("User không tồn tại");
                });

        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(request.getBalance())
                .build();

        log.info("Tạo tài khoản thành công cho userId={}", user.getId());

        return accountRepository.save(account);
    }
}