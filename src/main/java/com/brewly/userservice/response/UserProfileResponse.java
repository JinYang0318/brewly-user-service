package com.brewly.userservice.response;

import com.brewly.userservice.dto.BaseAuditDTO;
import com.brewly.userservice.dto.UserProfileDTO;
import lombok.*;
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
