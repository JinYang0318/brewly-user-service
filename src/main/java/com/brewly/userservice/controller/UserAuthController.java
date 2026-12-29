package com.brewly.userservice.controller;

import com.brewly.userservice.constant.EndpointConstant;
import com.brewly.userservice.request.UsersLoginRequest;
import com.brewly.userservice.response.UsersLoginResponse;
import com.brewly.userservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class UserAuthController {
    private final AuthService authService;

    @PostMapping(EndpointConstant.LOGIN_USER)
    public ResponseEntity<UsersLoginResponse> login(@RequestBody UsersLoginRequest usersLoginRequest) {
        return ResponseEntity.ok(authService.login(usersLoginRequest));
    }
}
