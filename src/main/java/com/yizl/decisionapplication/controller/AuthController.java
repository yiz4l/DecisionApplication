package com.yizl.decisionapplication.controller;

import com.yizl.decisionapplication.common.Result;
import com.yizl.decisionapplication.common.ResultCode;
import com.yizl.decisionapplication.dto.LoginRequest;
import com.yizl.decisionapplication.dto.LoginResponse;
import com.yizl.decisionapplication.dto.RegisterRequest;
import com.yizl.decisionapplication.dto.TokenRefreshRequest;
import com.yizl.decisionapplication.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public Result<?> register(@RequestBody RegisterRequest request){
        boolean regSuccess = authService.register(request);
        if (regSuccess){
            return Result.success();
        }
        return Result.fail(ResultCode.PARAM_ERROR);
    }

    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest request){
        return Result.success(authService.login(request));
    }

    @PostMapping("/logout")
    public Result<?> logout(@RequestBody TokenRefreshRequest request){
        authService.logout(request.getUsername());
        return Result.success();
    }

    @PostMapping("/refresh")
    public Result<?> refresh(@RequestBody TokenRefreshRequest request){
        return Result.success(authService.refresh(request.getUsername(), request.getRole()));
    }
}
