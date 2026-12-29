package com.brewly.userservice.request;

import com.brewly.userservice.dto.UserProfileDTO;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserProfileRequest {
    UserProfileDTO userProfileDto;
}
