package com.brewly.userservice.mapper;

import com.brewly.userservice.model.Users;
import com.brewly.userservice.request.UserProfileCreateRequest;
import com.brewly.userservice.util.DateTimeUtil;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.security.crypto.password.PasswordEncoder;

@Mapper(
        componentModel = "spring",
        uses = DateTimeUtil.class
)
public interface UsersMapper {

    @Mapping(target = "userId", ignore = true)
    @Mapping(
            target = "password",
            expression = "java(passwordEncoder.encode(request.getPassword()))"
    )
    @Mapping(target = "role", constant = "CUSTOMER")
    @Mapping(target = "isActive", constant = "1")
    @Mapping(target = "userProfile", ignore = true)
    @Mapping(target = "createdBy", constant = "SYSTEM")
    @Mapping(
            target = "createdDate",
            expression = "java(java.time.LocalDateTime.now())"
    )
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    Users mapToEntity(
            UserProfileCreateRequest request,
            @Context PasswordEncoder passwordEncoder
    );
}
