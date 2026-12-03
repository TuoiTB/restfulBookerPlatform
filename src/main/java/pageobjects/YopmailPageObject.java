package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.YopmailPageUI;

public class YopmailPageObject extends BasePage {
    private final WebDriver driver;

    public YopmailPageObject(WebDriver driver) {
        this.driver = driver;
    }

    public void inputToEmail(String email) {
        waitForElementVisible(driver, YopmailPageUI.EMAIL_TEXTBOX);
        sendKeyToElement(driver, YopmailPageUI.EMAIL_TEXTBOX, email);
    }

    public void clickToCheckInboxButton() {
        waitForElementClickable(driver, YopmailPageUI.CHECK_INBOX_BUTTON);
        clickToElement(driver, YopmailPageUI.CHECK_INBOX_BUTTON);
    }

    public void clickToRefreshButton() {
        waitForElementClickable(driver, YopmailPageUI.REFRESH_BUTTON);
        clickToElement(driver, YopmailPageUI.REFRESH_BUTTON);
    }

    public String getSenderName() {
        waitForElementVisible(driver, YopmailPageUI.SENDER_NAME_LABEL);
        return getElementText(driver, YopmailPageUI.SENDER_NAME_LABEL);
    }

    public boolean isIigRegistrationDisplayed() {
        switchToInboxIframe();
        waitForElementVisible(driver, YopmailPageUI.IIG_REGISTRATION_LABEL);
        return isElementDisplayed(driver, YopmailPageUI.IIG_REGISTRATION_LABEL);
    }

    public void clickToMailConfirmButton() {
        switchToInboxIframe();
        waitForElementClickable(driver, YopmailPageUI.MAIL_CONFIRM_BUTTON);
        clickToElementByJS(driver, YopmailPageUI.MAIL_CONFIRM_BUTTON);
    }

    public boolean isAccountConfirmationDisplayed() {
        switchToMailIframe();
        waitForElementVisible(driver, YopmailPageUI.ACCOUNT_CONFIRMATION_TITLE);
        return isElementDisplayed(driver, YopmailPageUI.ACCOUNT_CONFIRMATION_TITLE);
    }

    public void clickToConfirmAccountLink(String email) {
        switchToMailIframe();
        waitForElementClickable(driver, YopmailPageUI.DYNAMIC_CONFIRM_ACCOUNT_LINK_BY_EMAIL, email);
        clickToElement(driver, YopmailPageUI.DYNAMIC_CONFIRM_ACCOUNT_LINK_BY_EMAIL, email);
    }

    private void switchToInboxIframe() {
        switchToFrame(driver, YopmailPageUI.INBOX_IFRAME);
    }

    private void switchToMailIframe() {
        switchToFrame(driver, YopmailPageUI.MAIL_IFRAME);
    }
}
