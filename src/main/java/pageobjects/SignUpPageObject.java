package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.SignUpPageUI;

public class SignUpPageObject extends BasePage {
    private final WebDriver driver;

    public SignUpPageObject(WebDriver driver) {
        this.driver = driver;
    }

    public void clickToSignUpButton() {
        waitForElementClickable(driver, SignUpPageUI.SIGN_UP_BUTTON);
        clickToElement(driver, SignUpPageUI.SIGN_UP_BUTTON);
    }

    public void clickToSignUpLink() {
        waitForElementClickable(driver, SignUpPageUI.SIGN_UP_LINK);
        clickToElement(driver, SignUpPageUI.SIGN_UP_LINK);
    }

    public void inputToEmail(String email) {
        waitForElementVisible(driver, SignUpPageUI.EMAIL_TEXTBOX);
        sendKeyToElement(driver, SignUpPageUI.EMAIL_TEXTBOX, email);
    }

    public void inputToFullName(String fullName) {
        waitForElementVisible(driver, SignUpPageUI.FULL_NAME_TEXTBOX);
        sendKeyToElement(driver, SignUpPageUI.FULL_NAME_TEXTBOX, fullName);
    }

    public void inputToPhoneNumber(String phoneNumber) {
        waitForElementVisible(driver, SignUpPageUI.PHONE_NUMBER_TEXTBOX);
        sendKeyToElement(driver, SignUpPageUI.PHONE_NUMBER_TEXTBOX, phoneNumber);
    }

    public void inputToPassword(String password) {
        waitForElementVisible(driver, SignUpPageUI.PASSWORD_TEXTBOX);
        sendKeyToElement(driver, SignUpPageUI.PASSWORD_TEXTBOX, password);
    }

    public void inputToConfirmPassword(String confirmPassword) {
        waitForElementVisible(driver, SignUpPageUI.CONFIRM_PASSWORD_TEXTBOX);
        sendKeyToElement(driver, SignUpPageUI.CONFIRM_PASSWORD_TEXTBOX, confirmPassword);
    }

    public boolean isRequiredMessageDisplayedByFieldName(String fieldName) {
        waitForElementVisible(driver, SignUpPageUI.DYNAMIC_REQUIRED_MESSAGE_BY_FIELD_NAME, fieldName);
        return isElementDisplayed(driver, SignUpPageUI.DYNAMIC_REQUIRED_MESSAGE_BY_FIELD_NAME, fieldName);
    }

    public boolean isSignUpSuccessfullyMessageDisplayed() {
        waitForElementVisible(driver, SignUpPageUI.SIGN_UP_SUCCESSFULLY_MESSAGE);
        return isElementDisplayed(driver, SignUpPageUI.SIGN_UP_SUCCESSFULLY_MESSAGE);
    }

    public boolean isEmailErrorMessageDisplayed() {
        waitForElementVisible(driver, SignUpPageUI.EMAIL_ERROR_MESSAGE);
        return isElementDisplayed(driver, SignUpPageUI.EMAIL_ERROR_MESSAGE);
    }

    public boolean isEmailExistedMessageDisplayed() {
        waitForElementVisible(driver, SignUpPageUI.EMAIL_EXISTED_MESSAGE);
        return isElementDisplayed(driver, SignUpPageUI.EMAIL_EXISTED_MESSAGE);
    }

    public boolean isPasswordErrorMessageDisplayed() {
        waitForElementVisible(driver, SignUpPageUI.PASSWORD_ERROR_MESSAGE);
        return isElementDisplayed(driver, SignUpPageUI.PASSWORD_ERROR_MESSAGE);
    }

    public boolean isConfirmPasswordErrorMessageDisplayed() {
        waitForElementVisible(driver, SignUpPageUI.CONFIRM_PASSWORD_ERROR_MESSAGE);
        return isElementDisplayed(driver, SignUpPageUI.CONFIRM_PASSWORD_ERROR_MESSAGE);
    }
}
