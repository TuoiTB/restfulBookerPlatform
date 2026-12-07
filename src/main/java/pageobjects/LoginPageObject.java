package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.LoginPageUI;

public class LoginPageObject extends BasePage {
    private final WebDriver driver;

    public LoginPageObject(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Bấm Login khi dữ liệu không hợp lệ: trang không chuyển đi, dùng để kiểm tra thông báo lỗi.
     * Đăng nhập thành công thì dùng {@link #loginToSystem(String, String)}.
     */
    public void clickToLoginButton() {
        waitForElementClickable(driver, LoginPageUI.LOGIN_BUTTON);
        clickToElement(driver, LoginPageUI.LOGIN_BUTTON);
    }

    public DashBoardPageObject loginToSystem(String email, String password) {
        inputToEmail(email);
        inputToPassword(password);
        clickToLoginButton();
        return PageGeneratorManager.getDashBoardPage(driver);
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
}
