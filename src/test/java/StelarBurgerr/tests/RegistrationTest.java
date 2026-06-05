package StelarBurgerr.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import StelarBurgerr.pageobject.LoginPage;
import StelarBurgerr.pageobject.MainPage;
import StelarBurgerr.pageobject.RegisterPage;

import static org.junit.Assert.assertTrue;
import static StelarBurgerr.constants.TestConstants.*;

public class RegistrationTest extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Description("Проверка успешной регистрации пользователя с валидными данными")
    public void successfulRegistrationTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccountButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();

        String testEmail = generateUniqueEmail();

        registerPage.register(USER_NAME, testEmail, VALID_PASSWORD);

        usersToCleanup.add(testEmail);

        assertTrue("Должна отображаться страница логина после регистрации",
                loginPage.isLoginPageLoaded());
    }

    @Test
    @DisplayName("Ошибка при вводе короткого пароля")
    @Description("Проверка ошибки валидации при вводе пароля менее 6 символов")
    public void registrationWithShortPasswordTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccountButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();

        String testEmail = generateUniqueEmail();

        registerPage.register(USER_NAME, testEmail, INVALID_PASSWORD); // INVALID_PASSWORD = "12345"

        usersToCleanup.add(testEmail);

        String error = registerPage.getPasswordError();
        assertTrue("Должна отображаться ошибка о коротком пароле",
                error.contains("Некорректный пароль"));
    }
}