package reportconfig;

import commons.BaseTest;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Khi test fail: chụp màn hình và đính kèm vào Allure report.
 */
public class AllureTestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult testResult) {
        Object testInstance = testResult.getInstance();
        if (!(testInstance instanceof BaseTest baseTest) || baseTest.getDriver() == null) {
            return;
        }
        saveScreenshotPNG(testResult.getName(), baseTest.getDriver());
        saveTextLog(testResult.getMethod().getMethodName() + " failed and screenshot taken!");
    }

    @Attachment(value = "Screenshot of {0}", type = "image/png")
    public static byte[] saveScreenshotPNG(String testName, WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @Attachment(value = "Text attachment of {0}", type = "text/plain")
    public static String saveTextLog(String message) {
        return message;
    }

    @Attachment(value = "{0}", type = "text/html")
    public static String attachHtml(String html) {
        return html;
    }
}
