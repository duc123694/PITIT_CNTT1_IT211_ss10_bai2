package com.btvn.bai2.controller;

import com.btvn.bai2.dto.CreateAccountRequest;
import com.btvn.bai2.entity.UserAccount;
import com.btvn.bai2.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public UserAccount create(@RequestBody CreateAccountRequest request) {
        return accountService.createAccount(request);
    }
}