package com.brewly.userservice.service.impl;

import com.brewly.userservice.constant.ErrorCode;
import com.brewly.userservice.exception.NotFoundException;
import com.brewly.userservice.mapper.UserProfileMapper;
import com.brewly.userservice.model.Users;
import com.brewly.userservice.repository.UserProfileRepository;
import com.brewly.userservice.repository.UsersRepository;
import com.brewly.userservice.response.UserProfileResponse;
import com.brewly.userservice.service.UserRetrievalService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserRetrievalServiceImpl implements UserRetrievalService {

    private final UserProfileRepository userProfileRepository;
    private final UserProfileMapper userProfileMapper;

    @Override
    public UserProfileResponse findUserProfileByUserProfileId(Long userProfileId)
            throws NotFoundException {

        return userProfileRepository.findById(userProfileId)
                .map(userProfileMapper::mapToResponse)
                .orElseThrow(() ->
                        new NotFoundException(ErrorCode.USER_NOT_FOUND, userProfileId)
                );
    }
}
