package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.YopmailPageUI;

import java.util.Set;

public class YopmailPageObject extends BasePage {
    private static final long MAIL_ARRIVAL_TIMEOUT_IN_SECOND = 90;
    private static final long MAIL_REFRESH_INTERVAL_IN_SECOND = 5;

    private final WebDriver driver;

    public YopmailPageObject(WebDriver driver) {
        this.driver = driver;
    }

    public void openInbox(String yopmailUrl, String email) {
        openUrl(driver, yopmailUrl);
        waitForElementVisible(driver, YopmailPageUI.EMAIL_TEXTBOX);
        sendKeyToElement(driver, YopmailPageUI.EMAIL_TEXTBOX, email);
        waitForElementClickable(driver, YopmailPageUI.CHECK_INBOX_BUTTON);
        clickToElement(driver, YopmailPageUI.CHECK_INBOX_BUTTON);
        waitForElementVisible(driver, YopmailPageUI.REFRESH_BUTTON);
    }

    /**
     * Bấm refresh hộp thư tới khi có mail xác nhận, bấm link xác nhận (mở tab mới) và chuyển sang tab đó.
     */
    public HomePageObject clickToConfirmAccountLink(String email) {
        waitForCondition(driver, webDriver -> isConfirmAccountLinkArrived(email),
                MAIL_ARRIVAL_TIMEOUT_IN_SECOND, MAIL_REFRESH_INTERVAL_IN_SECOND);
        Set<String> windowIDsBefore = getAllWindowIDs(driver);
        waitForElementClickable(driver, YopmailPageUI.DYNAMIC_CONFIRM_ACCOUNT_LINK_BY_EMAIL, email);
        clickToElement(driver, YopmailPageUI.DYNAMIC_CONFIRM_ACCOUNT_LINK_BY_EMAIL, email);
        switchToNewWindow(driver, windowIDsBefore);
        return PageGeneratorManager.getHomePage(driver);
    }

    private boolean isConfirmAccountLinkArrived(String email) {
        switchToDefaultContent(driver);
        waitForElementClickable(driver, YopmailPageUI.REFRESH_BUTTON);
        clickToElement(driver, YopmailPageUI.REFRESH_BUTTON);
        switchToFrame(driver, YopmailPageUI.MAIL_IFRAME);
        return !isElementUndisplayed(driver, YopmailPageUI.DYNAMIC_CONFIRM_ACCOUNT_LINK_BY_EMAIL, email);
    }
}
