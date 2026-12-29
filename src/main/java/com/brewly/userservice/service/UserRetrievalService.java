package com.brewly.userservice.service;

import com.brewly.userservice.exception.NotFoundException;
import com.brewly.userservice.response.UserProfileResponse;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public interface UserRetrievalService {

    UserProfileResponse findUserProfileByUserProfileId(Long userProfileId) throws NotFoundException;
}
