package com.chuangda.auth.controller;

import com.chuangda.common.web.ApiResponse;
import jakarta.validation.constraints.NotBlank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Validated
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody LoginRequest request) {
        log.info("AuthController.login >>> 用户尝试登录 username={}", request.username());
        LoginResponse response = new LoginResponse(
                "token-" + UUID.randomUUID(),
                UUID.randomUUID().toString(),
                List.of("EMPLOYEE")
        );
        return ApiResponse.ok(response);
    }

    public record LoginRequest(@NotBlank String username, @NotBlank String password) {}

    public record LoginResponse(String token, String userId, List<String> roleCodes) {}
}
