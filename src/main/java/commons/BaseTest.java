package commons;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.UUID;

/**
 * Các hàm dùng chung cho mọi test class: mở/đóng browser, sinh dữ liệu ngẫu nhiên, soft assert.
 */
public class BaseTest {
    private static final Random RANDOM = new Random();
    private static final String RANDOM_EMAIL_PREFIX = "auto";
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    private static final String RANDOM_EMAIL_DOMAIN = "@test.com";
    private static final String PHONE_NUMBER_PREFIX = "0962065";
    private static final String KEEP_FILE_NAME = "environment.properties";

    protected final Logger log;
    private WebDriver driver;
    private String baseUrl;

    protected BaseTest() {
        log = LogManager.getLogger(getClass());
    }

    public WebDriver getDriver() {
        return driver;
    }

    protected WebDriver getBrowserEnvironment(String browserName, String serverName) {
        BrowserList browser = BrowserList.valueOf(browserName.toUpperCase());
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
                throw new IllegalArgumentException("Browser is not supported: " + browserName);
        }

        driver.manage().window().setPosition(new Point(0, 0));
        driver.manage().window().setSize(new Dimension(1920, 1080));
        baseUrl = getUrlByServerName(serverName);
        driver.get(baseUrl);
        return driver;
    }

    /**
     * URL trang chủ của server đang chạy, có sau khi gọi {@link #getBrowserEnvironment(String, String)}.
     */
    protected String getBaseUrl() {
        return baseUrl;
    }

    /**
     * Xoá cookie của domain đang mở, ví dụ để quên phiên đăng nhập. Dùng trong @Before.../@After....
     */
    protected void deleteAllCookies() {
        driver.manage().deleteAllCookies();
    }

    /**
     * Mở một URL. Dùng trong @Before.../@After... để đưa trang về trạng thái biết trước.
     */
    protected void openUrl(String url) {
        driver.get(url);
    }

    private String getUrlByServerName(String serverName) {
        ServerList server = ServerList.valueOf(serverName.toUpperCase());
        switch (server) {
            case TEST:
                return "https://automationintesting.online";
            case DEV:
            case STAGING:
            case LIVE:
                throw new IllegalArgumentException("No URL configured for server: " + serverName);
            default:
                throw new IllegalArgumentException("Server is not supported: " + serverName);
        }
    }

    /**
     * Sinh email không trùng, truy vết được: auto_[testName]_[yyyyMMddHHmmss]_[4 ký tự ngẫu nhiên]@test.com.
     */
    protected String generateRandomEmail(String testName) {
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
        String randomPart = UUID.randomUUID().toString().substring(0, 4);
        return String.join("_", RANDOM_EMAIL_PREFIX, testName, timestamp, randomPart) + RANDOM_EMAIL_DOMAIN;
    }

    /**
     * Sinh số điện thoại 11 chữ số ngẫu nhiên.
     */
    protected String getRandomPhoneNumber() {
        return PHONE_NUMBER_PREFIX + String.format("%04d", RANDOM.nextInt(10000));
    }

    protected void quitBrowserDriver() {
        String browserDriverName = getBrowserDriverName();
        try {
            if (driver != null) {
                driver.manage().deleteAllCookies();
                driver.quit();
            }
        } catch (Exception e) {
            log.info("Cannot quit browser: " + e.getMessage());
        } finally {
            killBrowserDriverProcess(browserDriverName);
        }
    }

    private String getBrowserDriverName() {
        String driverInstanceName = String.valueOf(driver).toLowerCase();
        log.info("Driver instance name = " + driverInstanceName);
        if (driverInstanceName.contains("chrome")) {
            return "chromedriver";
        } else if (driverInstanceName.contains("firefox")) {
            return "geckodriver";
        } else if (driverInstanceName.contains("edge")) {
            return "msedgedriver";
        } else {
            return "safaridriver";
        }
    }

    private void killBrowserDriverProcess(String browserDriverName) {
        String osName = GlobalConstants.OS_NAME.toLowerCase();
        log.info("OS name = " + osName);
        String[] command = osName.contains("windows")
                ? new String[]{"taskkill", "/F", "/FI", "IMAGENAME eq " + browserDriverName + "*"}
                : new String[]{"pkill", browserDriverName};
        try {
            Runtime.getRuntime().exec(command).waitFor();
        } catch (IOException e) {
            log.error("Cannot kill browser driver process: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    protected boolean verifyTrue(boolean condition) {
        try {
            Assert.assertTrue(condition);
            return logPassed();
        } catch (Throwable e) {
            return recordFailure(e);
        }
    }

    protected boolean verifyFalse(boolean condition) {
        try {
            Assert.assertFalse(condition);
            return logPassed();
        } catch (Throwable e) {
            return recordFailure(e);
        }
    }

    protected boolean verifyEquals(Object actual, Object expected) {
        try {
            Assert.assertEquals(actual, expected);
            return logPassed();
        } catch (Throwable e) {
            return recordFailure(e);
        }
    }

    private boolean logPassed() {
        log.info("----------PASSED----------");
        return true;
    }

    private boolean recordFailure(Throwable e) {
        log.info("----------FAILED----------");
        VerificationFailures.getFailures().addFailureForTest(Reporter.getCurrentTestResult(), e);
        Reporter.getCurrentTestResult().setThrowable(e);
        return false;
    }

    @BeforeSuite
    public void deleteFileInReport() {
        deleteAllFileInFolder("reportNGImage");
        deleteAllFileInFolder("allure-json");
        deleteAllFileInFolder("logs");
    }

    public void deleteAllFileInFolder(String folderName) {
        File[] files = new File(GlobalConstants.RELATIVE_PROJECT_PATH, folderName).listFiles();
        if (files == null) {
            return;
        }
        for (File file : files) {
            if (file.isFile() && !file.getName().equals(KEEP_FILE_NAME) && !file.delete()) {
                log.info("Cannot delete file: " + file.getPath());
            }
        }
    }
}
