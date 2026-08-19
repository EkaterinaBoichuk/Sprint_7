package util;

import pojo.Courier;
import pojo.Order;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TestDataGenerator {

    public static Courier randomCourier() {
        String unique = UUID.randomUUID().toString().substring(0, 8);
        return new Courier("courier_" + unique, "password_" + unique, "Test");
    }

    public static Map<String, String> courierBodyMissingField(String fieldToOmit) {
        Courier courier = randomCourier();
        Map<String, String> body = new HashMap<>();
        body.put("login", courier.getLogin());
        body.put("password", courier.getPassword());
        body.put("firstName", courier.getFirstName());
        body.remove(fieldToOmit);
        return body;
    }

    public static Map<String, String> credentialsBodyMissingField(Courier courier, String fieldToOmit) {
        Map<String, String> body = new HashMap<>();
        body.put("login", courier.getLogin());
        body.put("password", courier.getPassword());
        body.remove(fieldToOmit);
        return body;
    }

    public static Order randomOrder(List<String> color) {
        return new Order("Naruto", "Uchiha", "Konoha, 142 apt.", "4",
                "+7 800 355 35 35", 5, "2026-08-25", "Saske, come back to Konoha", color);
    }

    private TestDataGenerator() {
    }
}
