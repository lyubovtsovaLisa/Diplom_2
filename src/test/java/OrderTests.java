import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import pojo.OrderInfo;
import pojo.UserInfo;

import java.util.List;

import static data.Constants.*;
import static data.Constants.getUserWithRandomEmail;
import static java.net.HttpURLConnection.HTTP_BAD_REQUEST;
import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.CoreMatchers.hasItems;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.is;

public class OrderTests extends BaseAPITest {
    private UserInfo userInfo;
    private OrderInfo orderInfo;
    private String accessToken;
    private List<String> ingredients;
    @Before
    public void localSetUp() {
        userInfo= getUserWithRandomEmail();
        accessToken=userSteps.createUser(userInfo).path("accessToken");
    }

    @Test
    @DisplayName("Заказ с авторизацией и верными хэшами ингредиентов")
    @Description("Заказ оформлен - статус 200, success: true, данные клиента и заказа в теле ответа")
    public void createOrderWithAuthTest(){
        ingredients=List.of(BUN_HASH, MAIN_HASH, SAUSE_HASH);
        orderInfo=new OrderInfo(ingredients);
        orderSteps.createOrderWithAuth(orderInfo, accessToken).then()
                .statusCode(HTTP_OK)
                .body("success", is(true))
                .body("order.ingredients", notNullValue())
                .body("order.ingredients._id", hasItems(BUN_HASH, MAIN_HASH, SAUSE_HASH))
                .body("order.owner.name", is(userInfo.getName()))
                .body("order.owner.email", is(userInfo.getEmail()));

    }
    @Test
    @DisplayName("Заказ без авторизации и верными хэшами ингредиентов")
    @Description("Заказ оформлен - статус 200, success: true")
    public void createOrderWithoutAuthTest(){
        ingredients=List.of(BUN_HASH, MAIN_HASH, SAUSE_HASH);
        orderInfo=new OrderInfo(ingredients);
        orderSteps.createOrderWithoutAuth(orderInfo).then()
                .statusCode(HTTP_OK)
                .body("success", is(true));
    }
    @Test
    @DisplayName("Заказ без ингредиентов")
    @Description("Заказ не оформлен - статус 400, success: false, и сообщение в теле ответа")
    public void createOrderWithoutIngredientsTest(){
        ingredients=List.of();
        orderInfo=new OrderInfo(ingredients);
        orderSteps.createOrderWithAuth(orderInfo, accessToken).then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("success", is(false))
                .body("message", is("Ingredient ids must be provided"));;
    }

    @Test
    @DisplayName("Заказ с неверным хэшем ингредиентов")
    @Description("Заказ не оформлен - статус 400, success: false")
    public void createOrderInvalidHashTest(){
        ingredients=List.of(INVALID_HASH);
        orderInfo=new OrderInfo(ingredients);
        orderSteps.createOrderWithAuth(orderInfo, accessToken).then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("success", is(false));
    }

    @After
    public void cleanUp() {
        if (accessToken != null) {
            userSteps.deleteUser(accessToken);
        }
    }
}
