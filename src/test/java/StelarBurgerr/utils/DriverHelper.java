package StelarBurgerr.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import static StelarBurgerr.utils.DriverConfig.*;

public class DriverHelper {

    protected WebDriver driver;

    public WebDriver initDriver() throws IOException {
        BrowserType browserType = getBrowserTypeFromProperties();

        switch (browserType) {
            case CHROME:
                driver = createChromeDriver();
                break;
            case YANDEX:
                driver = createYandexDriver();
                break;
            default:
                throw new RuntimeException("Browser undefined: " + browserType);
        }

        configureDriver();
        return driver;
    }

    private BrowserType getBrowserTypeFromProperties() throws IOException {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream(BROWSER_PROPERTIES_PATH)) {
            properties.load(fis);
        }
        String browserProperty = properties.getProperty("testBrowser", "CHROME").toUpperCase();
        System.out.println("Browser property: " + browserProperty);
        return BrowserType.valueOf(browserProperty);
    }

    private WebDriver createChromeDriver() {
        return new ChromeDriver();
    }

    private WebDriver createYandexDriver() {
        // Указываем путь к драйверу (можно заменить на WebDriverManager)
        System.setProperty("webdriver.chrome.driver", YANDEX_DRIVER_PATH);
        ChromeOptions options = new ChromeOptions();

        String yandexPath = findYandexBrowserPath();
        if (yandexPath == null) {
            throw new RuntimeException("Яндекс Браузер не найден на системе. Проверьте установку браузера.");
        }
        options.setBinary(yandexPath);
        return new ChromeDriver(options);
    }

    private String findYandexBrowserPath() {
        for (String path : YANDEX_BROWSER_PATHS) {
            if (new File(path).exists()) {
                System.out.println("Yandex browser found at: " + path);
                return path;
            }
        }
        System.out.println("Yandex browser not found in any known location");
        return null;
    }

    private void configureDriver() {
        // Неявное ожидание (глобально для всех элементов)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT_SECONDS));
        driver.manage().window().maximize();
        driver.get(BASE_URL);
    }
}