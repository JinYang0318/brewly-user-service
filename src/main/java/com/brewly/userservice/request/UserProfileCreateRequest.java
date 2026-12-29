package com.brewly.userservice.request;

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
