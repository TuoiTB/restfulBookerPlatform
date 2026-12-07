package commons;

import org.openqa.selenium.WebDriver;

/**
 * Giữ WebDriver riêng cho từng luồng (ThreadLocal), để chạy song song theo class không giẫm driver của nhau.
 * Browser mở trong @BeforeClass, nên hỗ trợ parallel="classes" hoặc "tests"; không hỗ trợ parallel="methods".
 */
public final class DriverManager {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver createDriver(BrowserList browser) {
        WebDriver driver = DriverFactory.createDriver(browser);
        DRIVER.set(driver);
        return driver;
    }

    /**
     * Driver của luồng hiện tại, null nếu luồng này chưa mở browser.
     */
    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            return;
        }
        try {
            driver.quit();
        } finally {
            DRIVER.remove();
        }
    }
}
