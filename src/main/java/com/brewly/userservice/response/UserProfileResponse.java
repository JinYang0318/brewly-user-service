package com.brewly.userservice.response;

import com.brewly.userservice.dto.BaseAuditDTO;
import com.brewly.userservice.dto.UserProfileDTO;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserProfileResponse {
    Long userProfileId;
    UserProfileDTO userProfileDto;
    BaseAuditDTO baseAuditDTO;
}
