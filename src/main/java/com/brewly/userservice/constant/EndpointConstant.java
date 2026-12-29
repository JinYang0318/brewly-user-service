package com.brewly.userservice.constant;

public class EndpointConstant {
    private EndpointConstant() {
        throw new IllegalStateException("Endpoint Constant Class");
    }

    //User Base Url
    public static final String USER_BASE_URL = "/api/brewly/user";

    //Variable
    public static final String USER_PROFILE_ID = "/{userProfileId}";

    //Unit
    private static final String USER_PROFILE = "/user_profile";

    //User Profile Endpoint
    public static final String FIND_USER_PROFILE = USER_BASE_URL + USER_PROFILE;
    public static final String FIND_USER_PROFILE_BY_USER_PROFILE_ID = USER_BASE_URL + USER_PROFILE + USER_PROFILE_ID;
    public static final String UPDATE_USER_PROFILE_BY_USER_PROFILE_ID = USER_BASE_URL + USER_PROFILE + USER_PROFILE_ID;
    public static final String DELETE_USER_PROFILE_BY_USER_PROFILE_ID = USER_BASE_URL + USER_PROFILE + USER_PROFILE_ID;
}
