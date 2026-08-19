package tests;

import client.OrderClient;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.notNullValue;

public class OrderListTest {

    private final OrderClient orderClient = new OrderClient();

    @Test
    @DisplayName("Список заказов возвращается в теле ответа")
    public void orderListIsReturnedInResponseBody() {
        Response response = orderClient.getOrders();

        response.then()
                .statusCode(200)
                .body("orders", notNullValue());
    }
}
