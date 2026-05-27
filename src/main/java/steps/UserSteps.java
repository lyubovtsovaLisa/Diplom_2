package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import pojo.UserInfo;
import pojo.UserLoginData;

import static data.Constants.*;
import static io.restassured.RestAssured.given;


public class UserSteps {
    @Step("Создание пользователя")
    public Response createUser(UserInfo userInfo){
        return given()
                .header("Content-type", "application/json")
                .body(userInfo)
                .post(CREATE_USER_ENDPOINT);
    }
    @Step("Логин пользователя в системе")
    public Response loginUser(UserLoginData loginUserData){
        return given()
                .header("Content-type", "application/json")
                .body(loginUserData)
                .post(LOGIN_USER_ENDPOINT);
    }

    @Step("Удалить пользователя")
    public Response deleteUser(String accessToken){
        return given().header("Content-type", "application/json")
                .header("Authorization", accessToken)
                .delete(DELETE_USER_ENDPOINT);
    }
}
