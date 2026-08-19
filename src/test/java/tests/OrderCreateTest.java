package tests;

import client.OrderClient;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pojo.Order;
import util.TestDataGenerator;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.notNullValue;

public class OrderCreateTest {

    private final OrderClient orderClient = new OrderClient();

    static Stream<Arguments> colorProvider() {
        return Stream.of(
                Arguments.of((Object) new String[]{"BLACK"}),
                Arguments.of((Object) new String[]{"GREY"}),
                Arguments.of((Object) new String[]{"BLACK", "GREY"}),
                Arguments.of((Object) null)
        );
    }

    @ParameterizedTest(name = "цвет: {0}")
    @MethodSource("colorProvider")
    @DisplayName("Заказ создаётся с любым набором цветов и содержит track")
    public void orderCanBeCreatedWithColor(String[] colors) {
        List<String> colorList = colors == null ? null : Arrays.asList(colors);
        Order order = TestDataGenerator.randomOrder(colorList);

        Response response = orderClient.create(order);

        response.then()
                .statusCode(201)
                .body("track", notNullValue());
    }
}
