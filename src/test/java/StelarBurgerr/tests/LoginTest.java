package StelarBurgerr.tests;

import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import StelarBurgerr.api.UserApi;
import StelarBurgerr.pageobject.LoginPage;
import StelarBurgerr.pageobject.MainPage;
import StelarBurgerr.pageobject.RecoverPasswordPage;
import StelarBurgerr.pageobject.RegisterPage;

import static org.junit.Assert.assertTrue;
import static StelarBurgerr.constants.TestConstants.INVALID_PASSWORD;
import static StelarBurgerr.constants.TestConstants.VALID_PASSWORD;

public class LoginTest extends BaseTest {


    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной странице")
    @Step("Проверка авторизации через кнопку 'Войти в аккаунт'")
    public void loginViaAccountButtonTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccountButton();
        String testUserEmail = UserApi.createUser();

        usersToCleanup.add(testUserEmail);

        loginPage.setEmail(testUserEmail);
        loginPage.setPassword(VALID_PASSWORD);
        loginPage.clickLoginButton();

        assertTrue("После успешной авторизации должна отображаться главная страница",
                mainPage.isMainPageLoaded());
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    @Step("Проверка авторизации через кнопку 'Личный кабинет'")
    public void loginViaPersonalAccountTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickPersonalAccountButton();
        String testUserEmail = UserApi.createUser();

        usersToCleanup.add(testUserEmail);

        loginPage.setEmail(testUserEmail);
        loginPage.setPassword(VALID_PASSWORD);
        loginPage.clickLoginButton();

        assertTrue("После успешной авторизации должна отображаться главная страница",
                mainPage.isMainPageLoaded());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Step("Проверка перехода на страницу логина с формы регистрации")
    public void loginFromRegistrationPageTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccountButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();
        LoginPage returnedLoginPage = registerPage.clickLoginLink();
        assertTrue("Должна отображаться страница логина", returnedLoginPage.isLoginPageLoaded());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Step("Проверка входа через форму восстановления пароля")
    public void loginFromPasswordRecoveryPageTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccountButton();
        loginPage.clickRecoverPasswordLink();                       // перешли на /forgot-password

        RecoverPasswordPage recoverPage = new RecoverPasswordPage(driver);
        LoginPage newLoginPage = recoverPage.clickLoginLink();     // клик по «Войти»

        String testUserEmail = UserApi.createUser();
        usersToCleanup.add(testUserEmail);

        newLoginPage.setEmail(testUserEmail);
        newLoginPage.setPassword(VALID_PASSWORD);
        newLoginPage.clickLoginButton();

        assertTrue("После входа должна открыться главная страница", mainPage.isMainPageLoaded());
    }

    @Test
    @DisplayName("Успешный вход с валидными данными")
    @Step("Проверка успешного входа с валидными учетными данными")
    public void successfulLoginTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccountButton();
        String testUserEmail = UserApi.createUser();

        usersToCleanup.add(testUserEmail);
        loginPage.setEmail(testUserEmail);
        loginPage.setPassword(VALID_PASSWORD);
        loginPage.clickLoginButton();

        assertTrue("После успешного входа должна отображаться главная страница",
                mainPage.isMainPageLoaded());
    }

    @Test
    @DisplayName("Ошибка при входе с неверным паролем")
    @Step("Проверка ошибки авторизации при вводе неверного пароля")
    public void loginWithInvalidPasswordTest() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccountButton();
        String testUserEmail = UserApi.createUser();
        usersToCleanup.add(testUserEmail);

        loginPage.setEmail(testUserEmail);
        loginPage.setPassword(INVALID_PASSWORD);
        loginPage.clickLoginButton();

        String error = loginPage.getErrorMessage();
        assertTrue("Должна отображаться ошибка при неверном пароле",
                !error.isEmpty());
    }
}