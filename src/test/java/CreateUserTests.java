import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import pojo.UserInfo;

import static data.Constants.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.is;

    @Feature("Создание пользователя")
    public class CreateUserTests extends BaseAPITest {
        private UserInfo userInfo;
        private String accessToken;
        @Test
        @DisplayName("Успешное создание пользователя со всеми полями")
        @Description("Пользователя можно создать, передав все поля - статус 200 и данные теле ответа")
        public void userCreatedWithAllFields() {
            userInfo = getUserWithRandomEmail();
            Response response =userSteps.createUser(userInfo);
            response
                    .then().assertThat()
                    .statusCode(HTTP_OK)
                    .body("success", is(true))
                    .body("accessToken", notNullValue())
                    .body("refreshToken", notNullValue())
                    .body("user.email", is(userInfo.getEmail()))
                    .body("user.name", is(userInfo.getName()));
            accessToken=response.path("accessToken");

        }

        @Test
        @DisplayName("Создание уже зарегестрированного пользователя")
        @Description("Нельзя создать дубликат пользователя - статус 403, success: false, и сообщение в теле ответа")
        public void cannotCreateDuplicate() {
            userInfo = getUserWithRandomEmail();
            Response response = userSteps.createUser(userInfo);
            accessToken=response.path("accessToken");
            userSteps.createUser(userInfo)
                    .then().assertThat()
                    .statusCode(HTTP_FORBIDDEN)
                    .body("success", is(false))
                    .body("message", is("User already exists"));


        }

        @Test
        @DisplayName("Создание пользователя без логина")
        @Description("Нельзя создать пользователя без логина - статус 403, success: false, и сообщение в теле ответа")
        public void cannotCreateWithoutLogin(){
            userInfo = new UserInfo(null, PASSWORD, NAME);
            Response response = userSteps.createUser(userInfo);
            accessToken=response.path("accessToken");
            response.then()
                    .statusCode(HTTP_FORBIDDEN)
                    .body("success", is(false))
                    .body("message", is("Email, password and name are required fields"));

        }

        @Test
        @DisplayName("Создание пользователя без пароля")
        @Description("Нельзя создать пользователя без пароля - статус 403, success: false, и сообщение в теле ответа")
        public void cannotCreateWithoutPassword(){
            userInfo = getUserWithRandomEmail();
            userInfo.setPassword(null);
            Response response = userSteps.createUser(userInfo);
            accessToken=response.path("accessToken");
            response.then()
                    .statusCode(HTTP_FORBIDDEN)
                    .body("message", is("Email, password and name are required fields"));
        }

        @Test
        @DisplayName("Создание пользователя без имени")
        @Description("Нельзя создать пользователя без имени - статус 403, success: false, и сообщение в теле ответа")
        public void cannotCreateWithoutName(){
            userInfo = getUserWithRandomEmail();
            userInfo.setName(null);
            Response response = userSteps.createUser(userInfo);
            accessToken=response.path("accessToken");
            response.then()
                    .statusCode(HTTP_FORBIDDEN)
                    .body("message", is("Email, password and name are required fields"));
        }

        @After
        public void cleanUp() {
            if (accessToken != null) {
                userSteps.deleteUser(accessToken);
            }
        }

    }
