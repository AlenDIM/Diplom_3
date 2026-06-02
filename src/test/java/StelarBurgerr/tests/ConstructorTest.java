package StelarBurgerr.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import StelarBurgerr.pageobject.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переходы по вкладкам конструктора")
    @Description("Проверяем, что работают переходы к разделам: Соусы, Начинки, Булки")
    public void allTabsWork() throws InterruptedException {
        MainPage mainPage = new MainPage(driver);

        mainPage.clickSaucesSection();
        Thread.sleep(500);
        assertTrue("Раздел Соусы не отображается", driver.getPageSource().contains("Соусы"));

        mainPage.clickFillingsSection();
        Thread.sleep(500);
        assertTrue("Раздел Начинки не отображается", driver.getPageSource().contains("Начинки"));

        mainPage.clickBunsSection();
        Thread.sleep(500);
        assertTrue("Раздел Булки не отображается", driver.getPageSource().contains("Булки"));
    }
}