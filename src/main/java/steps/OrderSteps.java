package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import pojo.OrderInfo;
import static data.Constants.CREATE_ORDERS_ENDPOINT;
import static io.restassured.RestAssured.given;

public class OrderSteps {
    @Step("Создание заказа неавторизованным пользователем")
    public Response createOrderWithoutAuth(OrderInfo orderInfo){
        return given()
                .header("Content-type", "application/json")
                .body(orderInfo)
                .post(CREATE_ORDERS_ENDPOINT);
    }
    @Step("Создание заказа авторизованным пользователем")
    public Response createOrderWithAuth(OrderInfo orderInfo, String accessToken){
        return given()
                .header("Content-type", "application/json")
                .header("Authorization", accessToken)
                .body(orderInfo)
                .post(CREATE_ORDERS_ENDPOINT);
    }
}
