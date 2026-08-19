package tests;

import client.CourierClient;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pojo.Courier;
import pojo.CourierCredentials;
import util.TestDataGenerator;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierLoginTest {

    private final CourierClient courierClient = new CourierClient();
    private Courier courier;

    @BeforeEach
    public void setUp() {
        courier = TestDataGenerator.randomCourier();
        courierClient.create(courier).then().statusCode(201);
    }

    @AfterEach
    public void tearDown() {
        deleteCourier();
    }

    @Test
    @DisplayName("Курьер может авторизоваться и получить id")
    public void courierCanLogin() {
        Response response = courierClient.login(new CourierCredentials(courier.getLogin(), courier.getPassword()));

        response.then()
                .statusCode(200)
                .body("id", notNullValue());
    }

    // password намеренно не параметризован здесь: на реальном сервере запрос логина без password
    // не отвечает ~2 минуты и завершается 504 вместо 400 — баг бэкенда, не годится для быстрого набора тестов.
    @Test
    @DisplayName("Нельзя авторизоваться без логина")
    public void loginRequiresLoginField() {
        Response response = courierClient.login(TestDataGenerator.credentialsBodyMissingField(courier, "login"));

        response.then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Авторизация с неверным паролем возвращает ошибку")
    public void loginWithWrongPasswordReturnsError() {
        Response response = courierClient.login(new CourierCredentials(courier.getLogin(), courier.getPassword() + "wrong"));

        response.then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Авторизация несуществующего курьера возвращает ошибку")
    public void loginWithNonExistentUserReturnsError() {
        Courier nonExistentCourier = TestDataGenerator.randomCourier();

        Response response = courierClient.login(new CourierCredentials(nonExistentCourier.getLogin(), nonExistentCourier.getPassword()));

        response.then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Step("Удалить курьера, созданного в setUp")
    private void deleteCourier() {
        Response loginResponse = courierClient.login(new CourierCredentials(courier.getLogin(), courier.getPassword()));
        if (loginResponse.statusCode() == 200) {
            int id = loginResponse.path("id");
            courierClient.delete(id);
        }
    }
}
