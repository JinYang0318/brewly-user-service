package com.brewly.userservice.controller;

import com.brewly.userservice.constant.EndpointConstant;
import com.brewly.userservice.request.UserProfileCreateRequest;
import com.brewly.userservice.response.UserProfileCreateResponse;
import com.brewly.userservice.service.UserCreateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class UserCreateController {
    private final UserCreateService userCreateService;

    @PostMapping(EndpointConstant.CREATE_USER_PROFILE)
    public ResponseEntity<UserProfileCreateResponse> createUserProfile(@RequestBody UserProfileCreateRequest userProfileCreateRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userCreateService.createUserProfile(userProfileCreateRequest));
    }
}
