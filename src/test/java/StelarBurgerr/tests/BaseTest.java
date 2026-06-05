package StelarBurgerr.tests;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import StelarBurgerr.api.UserApi;
import StelarBurgerr.utils.DriverHelper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BaseTest {

    protected WebDriver driver;
    protected List<String> usersToCleanup = new ArrayList<>();

    @Before
    public void startUp() throws IOException {
        DriverHelper driverHelper = new DriverHelper();
        driver = driverHelper.initDriver();
        usersToCleanup.clear();
    }

    @After
    public void tearDown() {
        for (String email : usersToCleanup) {
            UserApi.deleteUser(email);
        }
        if (driver != null) {
            driver.quit();
        }
    }
}