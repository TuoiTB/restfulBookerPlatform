package pageobjects.components;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageobjects.HomePageObject;
import pageobjects.PageGeneratorManager;
import pageui.components.AdminNavComponentUI;

/**
 * Thanh menu quản trị, dùng chung cho mọi trang admin. Trang admin nào cũng lấy qua {@code getAdminNav()}.
 */
public class AdminNavComponent extends BasePage {
    private final WebDriver driver;

    public AdminNavComponent(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Menu quản trị (link Report...) chỉ hiện sau khi đăng nhập thành công.
     */
    public boolean isDisplayed() {
        waitForElementVisible(driver, AdminNavComponentUI.REPORT_LINK);
        return isElementDisplayed(driver, AdminNavComponentUI.REPORT_LINK);
    }

    public HomePageObject clickToFrontPageLink() {
        waitForElementClickable(driver, AdminNavComponentUI.FRONT_PAGE_LINK);
        clickToElement(driver, AdminNavComponentUI.FRONT_PAGE_LINK);
        return PageGeneratorManager.getHomePage(driver);
    }

    /**
     * Đăng xuất: site xoá cookie token và chuyển về trang chủ.
     */
    public HomePageObject clickToLogoutButton() {
        waitForElementClickable(driver, AdminNavComponentUI.LOGOUT_BUTTON);
        clickToElement(driver, AdminNavComponentUI.LOGOUT_BUTTON);
        return PageGeneratorManager.getHomePage(driver);
    }
}
