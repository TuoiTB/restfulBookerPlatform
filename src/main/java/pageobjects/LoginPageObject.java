package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.CommonPageUI;
import pageui.LoginPageUI;

public class LoginPageObject extends BasePage {
    private final WebDriver driver;

    public LoginPageObject(WebDriver driver) {
        this.driver = driver;
    }

    public void clickToLoginLink() {
        closePopupIfDisplayed();
        waitForElementClickable(driver, LoginPageUI.LOGIN_LINK);
        clickToElement(driver, LoginPageUI.LOGIN_LINK);
    }

    public void clickToLoginButton() {
        waitForElementClickable(driver, LoginPageUI.LOGIN_BUTTON);
        clickToElement(driver, LoginPageUI.LOGIN_BUTTON);
    }

    public void inputToEmail(String email) {
        waitForElementVisible(driver, LoginPageUI.EMAIL_TEXTBOX);
        sendKeyToElement(driver, LoginPageUI.EMAIL_TEXTBOX, email);
    }

    public void inputToPassword(String password) {
        waitForElementVisible(driver, LoginPageUI.PASSWORD_TEXTBOX);
        sendKeyToElement(driver, LoginPageUI.PASSWORD_TEXTBOX, password);
    }

    public boolean isEmailNotVerifiedMessageDisplayed() {
        waitForElementVisible(driver, LoginPageUI.EMAIL_NOT_VERIFIED_MESSAGE);
        return isElementDisplayed(driver, LoginPageUI.EMAIL_NOT_VERIFIED_MESSAGE);
    }

    public boolean isEmailErrorMessageDisplayed() {
        waitForElementVisible(driver, LoginPageUI.EMAIL_ERROR_MESSAGE);
        return isElementDisplayed(driver, LoginPageUI.EMAIL_ERROR_MESSAGE);
    }

    public boolean isLoginErrorMessageDisplayed() {
        waitForElementVisible(driver, LoginPageUI.LOGIN_ERROR_MESSAGE);
        return isElementDisplayed(driver, LoginPageUI.LOGIN_ERROR_MESSAGE);
    }

    private void closePopupIfDisplayed() {
        if (!isElementUndisplayed(driver, CommonPageUI.POPUP_CLOSE_BUTTON)) {
            waitForElementClickable(driver, CommonPageUI.POPUP_CLOSE_BUTTON);
            clickToElement(driver, CommonPageUI.POPUP_CLOSE_BUTTON);
            waitForElementInvisible(driver, CommonPageUI.POPUP_CLOSE_BUTTON);
        }
    }
}
