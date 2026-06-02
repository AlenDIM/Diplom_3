package StelarBurgerr.utils;

public class DriverConfig {

    public static final String BASE_URL = "https://stellarburgers.education-services.ru/";
    public static final long IMPLICIT_WAIT_SECONDS = 20; // увеличено для стабильности

    // Путь к драйверу Яндекс Браузера (файл yandexdriver в resources)
    public static final String YANDEX_DRIVER_PATH = "src/test/resources/yandexdriver";

    // Путь к файлу конфигурации браузера
    public static final String BROWSER_PROPERTIES_PATH = "src/test/resources/browser.properties";

    // Возможные пути установки Яндекс Браузера на разных ОС
    public static final String[] YANDEX_BROWSER_PATHS = {
            "C:\\Users\\" + System.getProperty("user.name") + "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe"
    };
}