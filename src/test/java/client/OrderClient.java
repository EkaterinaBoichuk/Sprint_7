package client;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class OrderClient {

    @Step("Отправить запрос на создание заказа")
    public Response create(Object order) {
        return given()
                .baseUri(Endpoints.BASE_URI)
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(Endpoints.ORDERS);
    }

    @Step("Отправить запрос на получение списка заказов")
    public Response getOrders() {
        return given()
                .baseUri(Endpoints.BASE_URI)
                .when()
                .get(Endpoints.ORDERS);
    }
}
