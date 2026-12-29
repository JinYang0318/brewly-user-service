package com.brewly.userservice.constant;

public class EndpointConstant {
    private EndpointConstant() {
        throw new IllegalStateException("Endpoint Constant Class");
    }

    //User Base Url
    public static final String USER_BASE_URL = "/api/brewly/user";

    //CRUD
    private static final String CREATE = "/create";
    private static final String UPDATE = "/update";
    private static final String DELETE = "/delete";

    //Auth
    private static final String AUTH = "/auth";

    //Unit
    private static final String LOGIN = "/login";
    private static final String USER_PROFILE = "/user_profile";

    //Variable
    public static final String USER_PROFILE_ID = "/{userProfileId}";

    //User Auth Login
    public static final String LOGIN_USER = USER_BASE_URL + AUTH + LOGIN;

    //Create User Endpoint
    public static final String CREATE_USER_PROFILE = USER_BASE_URL + USER_PROFILE + CREATE;

    //User Profile Endpoint
    public static final String FIND_USER_PROFILE = USER_BASE_URL + USER_PROFILE;
    public static final String FIND_USER_PROFILE_BY_USER_PROFILE_ID = USER_BASE_URL + USER_PROFILE + USER_PROFILE_ID;
    public static final String UPDATE_USER_PROFILE_BY_USER_PROFILE_ID = USER_BASE_URL + USER_PROFILE + USER_PROFILE_ID;
    public static final String DELETE_USER_PROFILE_BY_USER_PROFILE_ID = USER_BASE_URL + USER_PROFILE + USER_PROFILE_ID;

}
