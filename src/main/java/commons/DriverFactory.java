package commons;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

/**
 * Tạo WebDriver theo loại browser, đặt sẵn vị trí và kích thước cửa sổ. Chỉ tạo, không giữ driver.
 */
public final class DriverFactory {
    private static final Dimension WINDOW_SIZE = new Dimension(1920, 1080);

    private DriverFactory() {
    }

    public static WebDriver createDriver(BrowserList browser) {
        WebDriver driver;
        switch (browser) {
            case CHROME:
                driver = new ChromeDriver();
                break;
            case FIREFOX:
                driver = new FirefoxDriver();
                break;
            case EDGE:
                driver = new EdgeDriver();
                break;
            case SAFARI:
                driver = new SafariDriver();
                break;
            default:
                throw new IllegalArgumentException("Browser is not supported: " + browser);
        }
        driver.manage().window().setPosition(new Point(0, 0));
        driver.manage().window().setSize(WINDOW_SIZE);
        return driver;
    }
}
