package commons;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeSuite;

import java.io.File;

/**
 * Lớp cha của mọi test class: mở/đóng browser, chuẩn bị trạng thái trang, soft assert, log.
 * Driver lấy từ {@link DriverManager}; dữ liệu ngẫu nhiên lấy từ utilities.DataFaker.
 */
public abstract class BaseTest {
    private static final String KEEP_FILE_NAME = "environment.properties";

    protected final Logger log;
    private String baseUrl;

    protected BaseTest() {
        log = LogManager.getLogger(getClass());
    }

    /**
     * Driver của luồng đang chạy test (AllureTestListener dùng để chụp màn hình).
     */
    public WebDriver getDriver() {
        return DriverManager.getDriver();
    }

    protected WebDriver getBrowserEnvironment(String browserName, String serverName) {
        WebDriver driver = DriverManager.createDriver(BrowserList.valueOf(browserName.toUpperCase()));
        baseUrl = ServerList.valueOf(serverName.toUpperCase()).getUrl();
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
        getDriver().manage().deleteAllCookies();
    }

    /**
     * Mở một URL. Dùng trong @Before.../@After... để đưa trang về trạng thái biết trước.
     */
    protected void openUrl(String url) {
        getDriver().get(url);
    }

    protected void quitBrowserDriver() {
        try {
            DriverManager.quitDriver();
        } catch (Exception e) {
            log.info("Cannot quit browser: " + e.getMessage());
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

    private void deleteAllFileInFolder(String folderName) {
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
