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
    public AdminNavComponent(WebDriver driver) {
        super(driver);
    }

    /**
     * Menu quản trị (link Report...) chỉ hiện sau khi đăng nhập thành công.
     */
    public boolean isDisplayed() {
        waitForElementVisible(AdminNavComponentUI.REPORT_LINK);
        return isElementDisplayed(AdminNavComponentUI.REPORT_LINK);
    }

    public HomePageObject clickToFrontPageLink() {
        waitForElementClickable(AdminNavComponentUI.FRONT_PAGE_LINK);
        clickToElement(AdminNavComponentUI.FRONT_PAGE_LINK);
        return PageGeneratorManager.getHomePage(driver);
    }

    /**
     * Đăng xuất: site xoá cookie token và chuyển về trang chủ.
     */
    public HomePageObject clickToLogoutButton() {
        waitForElementClickable(AdminNavComponentUI.LOGOUT_BUTTON);
        clickToElement(AdminNavComponentUI.LOGOUT_BUTTON);
        return PageGeneratorManager.getHomePage(driver);
    }
}
