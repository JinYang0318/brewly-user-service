package com.brewly.userservice.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserProfileCreateRequest {
    String firstName;
    String lastName;
    String preferredName;
    String email;
    String phoneNumber;
    String address;
    String city;
    String state;
    String country;
    String postalCode;
    String password;
}
