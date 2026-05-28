package data;

import pojo.UserInfo;

public class Constants {
    public static final String STAND_URL = "https://stellarburgers.education-services.ru/";

    public static final String CREATE_USER_ENDPOINT="/api/auth/register";
    public static final String LOGIN_USER_ENDPOINT="/api/auth/login";
    public static final String DELETE_USER_ENDPOINT="/api/auth/user";
    public static final String CREATE_ORDERS_ENDPOINT="/api/orders";

    public static final String PASSWORD = "testPass123!";
    public static final String INVALID_PASSWORD = "123testPass";
    public static final String NAME = "TestUser";
    private static final String EMAIL_DOMAIN = "@yandex.ru";
    private static final String EMAIL_PREFIX = "email";
    public static final String INVALID_EMAIL = "invemail@yandex.ru";

    public static final String INVALID_HASH = "invalidHash1234567891234";
    public static final String BUN_HASH =  "61c0c5a71d1f82001bdaaa6d";
    public static final String MAIN_HASH ="61c0c5a71d1f82001bdaaa70";
    public static final String SAUSE_HASH ="61c0c5a71d1f82001bdaaa75";

    public static UserInfo getUserWithRandomEmail() {
        String uniqueEmail = EMAIL_PREFIX + System.currentTimeMillis() + EMAIL_DOMAIN;
        return new UserInfo(uniqueEmail, PASSWORD, NAME);
    }
}
