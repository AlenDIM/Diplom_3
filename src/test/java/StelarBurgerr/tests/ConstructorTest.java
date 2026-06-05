package StelarBurgerr.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import StelarBurgerr.pageobject.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    private void waitForText(String text) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'" + text + "')]")));
    }

    @Test
    @DisplayName("Переход к разделу Соусы")
    @Description("Проверяем, что при клике на вкладку Соусы отображается раздел Соусы")
    public void saucesSectionShouldBeDisplayed() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesSection();
        waitForText("Соусы");
        assertTrue("Раздел Соусы не отображается", driver.getPageSource().contains("Соусы"));
    }

    @Test
    @DisplayName("Переход к разделу Начинки")
    @Description("Проверяем, что при клике на вкладку Начинки отображается раздел Начинки")
    public void fillingsSectionShouldBeDisplayed() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsSection();
        waitForText("Начинки");
        assertTrue("Раздел Начинки не отображается", driver.getPageSource().contains("Начинки"));
    }

    @Test
    @DisplayName("Переход к разделу Булки")
    @Description("Проверяем, что при клике на вкладку Булки отображается раздел Булки")
    public void bunsSectionShouldBeDisplayed() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesSection();
        mainPage.clickBunsSection();
        waitForText("Булки");
        assertTrue("Раздел Булки не отображается", driver.getPageSource().contains("Булки"));
    }
}