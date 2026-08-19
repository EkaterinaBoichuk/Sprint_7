package tests;

import client.CourierClient;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pojo.Courier;
import pojo.CourierCredentials;
import util.TestDataGenerator;

import static org.hamcrest.Matchers.equalTo;

public class CourierCreateTest {

    private final CourierClient courierClient = new CourierClient();
    private Courier courier;

    @AfterEach
    public void tearDown() {
        deleteCourierIfCreated();
    }

    @Test
    @DisplayName("Курьера можно создать")
    public void courierCanBeCreated() {
        courier = TestDataGenerator.randomCourier();

        Response response = courierClient.create(courier);

        response.then()
                .statusCode(201)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    public void cannotCreateDuplicateCourier() {
        courier = TestDataGenerator.randomCourier();
        courierClient.create(courier);

        Response duplicateResponse = courierClient.create(courier);

        duplicateResponse.then()
                .statusCode(409)
                .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @ParameterizedTest(name = "без поля \"{0}\"")
    @ValueSource(strings = {"login", "password"})
    @DisplayName("Нельзя создать курьера без обязательного поля")
    public void courierCannotBeCreatedWithoutRequiredField(String missingField) {
        Response response = courierClient.create(TestDataGenerator.courierBodyMissingField(missingField));

        response.then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Step("Удалить созданного в тесте курьера, если он был создан")
    private void deleteCourierIfCreated() {
        if (courier == null) {
            return;
        }
        Response loginResponse = courierClient.login(new CourierCredentials(courier.getLogin(), courier.getPassword()));
        if (loginResponse.statusCode() == 200) {
            int id = loginResponse.path("id");
            courierClient.delete(id);
        }
    }
}
