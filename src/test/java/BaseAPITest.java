import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.Before;
import steps.OrderSteps;
import steps.UserSteps;

import static data.Constants.STAND_URL;

public class BaseAPITest {
        UserSteps userSteps;
        OrderSteps orderSteps;
        @Before
        public void setUp() {
            RestAssured.baseURI = STAND_URL;
            RestAssured.replaceFiltersWith(new AllureRestAssured());
            userSteps = new UserSteps();
            orderSteps = new OrderSteps();
        }

}
