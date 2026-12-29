package com.brewly.userservice.service.impl;

import com.brewly.userservice.constant.ErrorCode;
import com.brewly.userservice.exception.ConflictException;
import com.brewly.userservice.mapper.UserProfileMapper;
import com.brewly.userservice.mapper.UsersMapper;
import com.brewly.userservice.model.UserProfile;
import com.brewly.userservice.model.Users;
import com.brewly.userservice.repository.UserProfileRepository;
import com.brewly.userservice.repository.UserRepository;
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

    private final UserRepository userRepository;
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
        if (userRepository.existsByEmail(email)) {
            throw new ConflictException(
                    ErrorCode.EMAIL_ALREADY_EXISTS.format(email)
            );
        }
    }

    private Users createUser(UserProfileCreateRequest request) {
        return userRepository.save(usersMapper.mapToEntity(request, passwordEncoder));
    }

    private UserProfile createUserProfile(UserProfileCreateRequest request, Users user){
        return userProfileRepository.save(userProfileMapper.mapToEntity(request, user));
    }
}
