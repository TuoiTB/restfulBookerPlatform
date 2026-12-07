package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.AdminLoginPageUI;

public class AdminLoginPageObject extends BasePage {
    private static final String ADMIN_ROOMS_PATH = "/admin/rooms";

    private final WebDriver driver;

    public AdminLoginPageObject(WebDriver driver) {
        this.driver = driver;
    }

    public void inputToUsername(String username) {
        waitForElementVisible(driver, AdminLoginPageUI.USERNAME_TEXTBOX);
        sendKeyToElement(driver, AdminLoginPageUI.USERNAME_TEXTBOX, username);
    }

    public void inputToPassword(String password) {
        waitForElementVisible(driver, AdminLoginPageUI.PASSWORD_TEXTBOX);
        sendKeyToElement(driver, AdminLoginPageUI.PASSWORD_TEXTBOX, password);
    }

    /**
     * Bấm Login khi dữ liệu không hợp lệ: trang không chuyển đi, dùng để kiểm tra thông báo lỗi.
     * Đăng nhập thành công thì dùng {@link #loginToAdmin(String, String)}.
     */
    public void clickToLoginButton() {
        waitForElementClickable(driver, AdminLoginPageUI.LOGIN_BUTTON);
        clickToElement(driver, AdminLoginPageUI.LOGIN_BUTTON);
    }

    public AdminRoomsPageObject loginToAdmin(String username, String password) {
        inputToUsername(username);
        inputToPassword(password);
        clickToLoginButton();
        return PageGeneratorManager.getAdminRoomsPage(driver);
    }

    /**
     * Mở thẳng URL trang quản lý phòng khi chưa đăng nhập: site phải đưa về form đăng nhập.
     */
    public AdminLoginPageObject openAdminRoomsPageWithoutLogin(String baseUrl) {
        openUrl(driver, baseUrl + ADMIN_ROOMS_PATH);
        return PageGeneratorManager.getAdminLoginPage(driver);
    }

    public boolean isLoginFormDisplayed() {
        waitForElementVisible(driver, AdminLoginPageUI.LOGIN_BUTTON);
        return isElementDisplayed(driver, AdminLoginPageUI.LOGIN_BUTTON);
    }

    public String getErrorMessageText() {
        waitForElementVisible(driver, AdminLoginPageUI.ERROR_MESSAGE);
        return getElementText(driver, AdminLoginPageUI.ERROR_MESSAGE);
    }
}
