package com.yizl.decisionapplication.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yizl.decisionapplication.Mapper.UserMapper;
import com.yizl.decisionapplication.common.JwtUtil;
import com.yizl.decisionapplication.common.ResultCode;
import com.yizl.decisionapplication.domain.User;
import com.yizl.decisionapplication.dto.LoginRequest;
import com.yizl.decisionapplication.dto.LoginResponse;
import com.yizl.decisionapplication.dto.RegisterRequest;
import com.yizl.decisionapplication.exception.ApiException;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserMapper userMapper;

    public AuthServiceImpl(UserMapper userMapper){
        this.userMapper = userMapper;
    }

    @Override
    public boolean register(RegisterRequest request) {
        User existing = userMapper.selectOne(
                new QueryWrapper<User>()
                        .eq("username", request.getUsername())
        );

        if (existing != null) return false;

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());
        userMapper.insert(user);
        return true;
    }

    public LoginResponse login(LoginRequest request){
        User user = userMapper.selectOne(
                new QueryWrapper<User>()
                        .eq("username", request.getUsername())
        );

        if (user == null){
            throw new ApiException(ResultCode.PARAM_ERROR, "Wrong username or password");
        }

        if (request.getPassword() != user.getPassword()){
            throw new ApiException(ResultCode.PARAM_ERROR, "Wrong username or password");
        }

        String token = JwtUtil.generateToken(user.getUsername(), user.getRole());

        LoginResponse response = new LoginResponse();
        response.setRole(user.getRole());
        response.setToken(token);
        response.setExpireTime(JwtUtil.getExpireTime());

        return response;
    }

    public LoginResponse refresh(String username, String role){
        String token = JwtUtil.generateToken(username, role);

        LoginResponse response = new LoginResponse();
        response.setExpireTime(JwtUtil.getExpireTime());
        response.setToken(token);
        response.setRole(role);

        return response;
    }

    public void logout(String username){

    }
}
