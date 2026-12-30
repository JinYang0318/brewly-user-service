package com.brewly.userservice.service;

import com.brewly.userservice.constant.ErrorCode;
import com.brewly.userservice.exception.NotFoundException;
import com.brewly.userservice.model.Users;
import com.brewly.userservice.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UsersRepository usersRepository;

    public UserDetails loadUserByUsername(String email) {

        Users user = usersRepository.findByEmail(email)
                .orElseThrow(() ->
                        new NotFoundException(
                                ErrorCode.USER_NOT_FOUND_BY_EMAIL,
                                email
                        )
                );

        validateUserActive(user);

        return User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .authorities("ROLE_" + user.getRole())
                .build();
    }

    private void validateUserActive(Users user) {
        if (!Integer.valueOf(1).equals(user.getIsActive())) {
            throw new DisabledException("Account is inactive");
        }
    }
}
