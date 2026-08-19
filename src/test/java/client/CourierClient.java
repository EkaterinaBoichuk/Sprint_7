package client;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CourierClient {

    @Step("Отправить запрос на создание курьера")
    public Response create(Object courier) {
        return given()
                .baseUri(Endpoints.BASE_URI)
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(Endpoints.COURIER);
    }

    @Step("Отправить запрос на авторизацию курьера")
    public Response login(Object credentials) {
        return given()
                .baseUri(Endpoints.BASE_URI)
                .contentType(ContentType.JSON)
                .body(credentials)
                .when()
                .post(Endpoints.COURIER_LOGIN);
    }

    @Step("Удалить курьера с id {id}")
    public Response delete(int id) {
        return given()
                .baseUri(Endpoints.BASE_URI)
                .when()
                .delete(Endpoints.COURIER + "/" + id);
    }
}
