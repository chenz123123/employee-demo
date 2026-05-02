package com.demo.controller;

import com.demo.config.IdempotentTokenManager;
import com.demo.dto.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TokenController {

    private final IdempotentTokenManager tokenManager;

    @GetMapping("/token")
    public Result<String> getToken() {
        String token = tokenManager.createToken();
        return Result.ok(token);
    }
}