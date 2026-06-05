package StelarBurgerr.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import StelarBurgerr.models.User;
import StelarBurgerr.utils.ApiConfig;

import static StelarBurgerr.constants.TestConstants.*;

public class UserApi {

    @Step("Создание тестового пользователя через API")
    public static String createUser() {
        String email = generateUniqueEmail();

        User user = new User(email, VALID_PASSWORD, USER_NAME);

        Response response = io.restassured.RestAssured.given()
                .spec(ApiConfig.getBaseSpec())
                .body(user)
                .when()
                .post("auth/register");

        if (response.getStatusCode() != 200) {
            throw new RuntimeException("Не удалось создать пользователя через API: " + response.getBody().asString());
        }

        return email;
    }

    @Step("Создание тестового пользователя через API с кастомными данными")
    public static String createUser(String email, String password, String name) {
        User user = new User(email, password, name);

        Response response = io.restassured.RestAssured.given()
                .spec(ApiConfig.getBaseSpec())
                .body(user)
                .when()
                .post("auth/register");

        if (response.getStatusCode() != 200) {
            throw new RuntimeException("Не удалось создать пользователя через API: " + response.getBody().asString());
        }

        return email;
    }

    @Step("Удаление пользователя через API")
    public static void deleteUser(String email) {
        try {
            StelarBurgerr.models.UserCredentials credentials =
                    new StelarBurgerr.models.UserCredentials(email, VALID_PASSWORD);

            Response loginResponse = io.restassured.RestAssured.given()
                    .spec(ApiConfig.getBaseSpec())
                    .body(credentials)
                    .when()
                    .post("auth/login");

            if (loginResponse.getStatusCode() == 200) {
                String token = loginResponse.jsonPath().getString("accessToken");

                if (token != null && !token.isEmpty()) {
                    io.restassured.RestAssured.given()
                            .spec(ApiConfig.getBaseSpec())
                            .header("Authorization", token)
                            .when()
                            .delete("auth/user")
                            .then()
                            .statusCode(202);
                }
            }
        } catch (Exception e) {
            System.out.println("Ошибка при удалении пользователя " + email + ": " + e.getMessage());
        }
    }
}