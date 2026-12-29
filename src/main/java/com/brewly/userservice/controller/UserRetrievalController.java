package com.brewly.userservice.controller;

import com.brewly.userservice.constant.EndpointConstant;
import com.brewly.userservice.response.UserProfileResponse;
import com.brewly.userservice.service.UserRetrievalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class UserRetrievalController {
    private final UserRetrievalService userRetrievalService;

    @GetMapping(EndpointConstant.FIND_USER_PROFILE_BY_USER_PROFILE_ID)
    public ResponseEntity<UserProfileResponse> findUserProfileByUserProfileId(@PathVariable Long userProfileId) {
        return ResponseEntity.ok().body(userRetrievalService.findUserProfileByUserProfileId(userProfileId));
    }
}
