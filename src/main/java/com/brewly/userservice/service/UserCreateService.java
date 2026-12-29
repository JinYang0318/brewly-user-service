package com.brewly.userservice.service;

import com.brewly.userservice.request.UserProfileCreateRequest;
import com.brewly.userservice.response.UserProfileCreateResponse;
import org.springframework.stereotype.Service;

@Service
public interface UserCreateService {
    UserProfileCreateResponse createUserProfile(UserProfileCreateRequest userProfileCreateRequest);
}
