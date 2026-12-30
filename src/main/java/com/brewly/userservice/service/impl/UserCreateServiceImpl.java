package com.brewly.userservice.service.impl;

import com.brewly.userservice.constant.ErrorCode;
import com.brewly.userservice.exception.ConflictException;
import com.brewly.userservice.mapper.UserProfileMapper;
import com.brewly.userservice.mapper.UsersMapper;
import com.brewly.userservice.model.UserProfile;
import com.brewly.userservice.model.Users;
import com.brewly.userservice.repository.UserProfileRepository;
import com.brewly.userservice.repository.UsersRepository;
import com.brewly.userservice.request.UserProfileCreateRequest;
import com.brewly.userservice.response.UserProfileCreateResponse;
import com.brewly.userservice.service.UserCreateService;
import com.brewly.userservice.util.ValidateUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserCreateServiceImpl implements UserCreateService {

    private final UsersRepository usersRepository;
    private final UserProfileRepository userProfileRepository;
    private final UsersMapper usersMapper;
    private final UserProfileMapper userProfileMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserProfileCreateResponse createUserProfile(UserProfileCreateRequest request) {
        ValidateUtil.validateUserProfileCreateRequest(request);
        validateEmailNotExists(request.getEmail());

        return userProfileMapper.mapToProfileCreateResponse(
                createUserProfile(request, createUser(request))
        );
    }

    private void validateEmailNotExists(String email) {
        if (usersRepository.existsByEmail(email)) {
            throw new ConflictException(
                    ErrorCode.EMAIL_ALREADY_EXISTS,
                    email
            );
        }
    }

    private Users createUser(UserProfileCreateRequest request) {
        return usersRepository.save(usersMapper.mapToEntity(request, passwordEncoder));
    }

    private UserProfile createUserProfile(UserProfileCreateRequest request, Users user) {
        return userProfileRepository.save(userProfileMapper.mapToEntity(request, user));
    }
}
