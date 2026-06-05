package StelarBurgerr.constants;

import net.datafaker.Faker;

public class TestConstants {

    private static final Faker faker = new Faker();
    public static final String VALID_PASSWORD = "123456";
    public static final String USER_NAME = "Дима";
    public static final String INVALID_PASSWORD = "1234";
    public static String generateUniqueEmail() {
        return faker.internet().emailAddress();
    }
}