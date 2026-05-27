import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import pojo.UserInfo;
import pojo.UserLoginData;

import static data.Constants.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

public class LoginUserTest extends BaseAPITest {
    private UserInfo userInfo;
    private UserLoginData userLoginData;
    private String accessToken;
    @Before
    public void localSetUp() {
        userInfo= getUserWithRandomEmail();
        accessToken=userSteps.createUser(userInfo).path("accessToken");
    }


    @Test
    @DisplayName("Успешный вход пользователя в систему")
    @Description("Успешный вход - статус 200, данные пользователя и токены в теле ответа")
    public void successfulLogin(){
        userLoginData = new UserLoginData(userInfo.getEmail(), userInfo.getPassword());
        userSteps.loginUser(userLoginData).then()
                .statusCode(HTTP_OK)
                .body("success", is(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue())
                .body("user.email", is(userInfo.getEmail()))
                .body("user.name", is(userInfo.getName()));
    }

    @Test
    @DisplayName("Вход с неверным паролем")
    @Description("Войти не удалось - статус 401 и сообщение в теле ответа")
    public void loginInvalidPassword(){
        userLoginData = new UserLoginData(userInfo.getEmail(), INVALID_PASSWORD);
        userSteps.loginUser(userLoginData).then()
                .statusCode(HTTP_UNAUTHORIZED)
                .body("success", is(false))
                .body("message", is("email or password are incorrect"));
    }
    @Test
    @DisplayName("Вход с неверным логином")
    @Description("Войти не удалось - статус 401 и сообщение в теле ответа")
    public void loginInvalidLogin(){
        userLoginData = new UserLoginData(INVALID_EMAIL, userInfo.getPassword());
        userSteps.loginUser(userLoginData).then()
                .statusCode(HTTP_UNAUTHORIZED)
                .body("success", is(false))
                .body("message", is("email or password are incorrect"));
    }


    @After
    public void cleanUp() {
        if (accessToken != null) {
            userSteps.deleteUser(accessToken);
        }
    }
}
