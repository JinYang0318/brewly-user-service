package com.brewly.userservice.mapper;

import com.brewly.userservice.dto.BaseAuditDTO;
import com.brewly.userservice.dto.UserProfileDTO;
import com.brewly.userservice.model.UserProfile;
import com.brewly.userservice.model.Users;
import com.brewly.userservice.request.UserProfileCreateRequest;
import com.brewly.userservice.response.UserProfileCreateResponse;
import com.brewly.userservice.response.UserProfileResponse;
import com.brewly.userservice.util.DateTimeUtil;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = DateTimeUtil.class)
public interface UserProfileMapper {

    @Mapping(target = "email", source = "userProfile.user.email")
    @Mapping(target = "role", source = "userProfile.user.role")
    @Mapping(target = "isActive", source = "userProfile.user.isActive")
    UserProfileDTO mapToDTO(UserProfile userProfile);

    @Mapping(target = "createdDate", source = "createdDate")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "updatedDate", source = "updatedDate")
    @Mapping(target = "updatedBy", source = "updatedBy")
    BaseAuditDTO mapToBaseAuditDTO(UserProfile userProfile);

    @Mapping(target = "userProfileId", source = "userProfileId")
    @Mapping(target = "userProfileDto", source = "userProfile")
    @Mapping(target = "baseAuditDTO", source = "userProfile")
    UserProfileResponse mapToResponse(UserProfile userProfile);

    @Mapping(target = "userProfileId", ignore = true)
    @Mapping(target = "user", source = "user")
    @Mapping(target = "createdBy", constant = "SYSTEM")
    @Mapping(
            target = "createdDate",
            expression = "java(java.time.LocalDateTime.now())"
    )
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    UserProfile mapToEntity(
            UserProfileCreateRequest request,
            Users user
    );

    @Mapping(target = "userId", source = "user.userId")
    @Mapping(target = "email", source = "user.email")
    @Mapping(target = "role", source = "user.role")
    @Mapping(target = "userProfileId", source = "userProfileId")
    UserProfileCreateResponse mapToProfileCreateResponse(UserProfile userProfile);
}
