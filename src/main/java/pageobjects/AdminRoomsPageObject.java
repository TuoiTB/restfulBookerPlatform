package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.AdminRoomsPageUI;

public class AdminRoomsPageObject extends BasePage {
    private final WebDriver driver;

    public AdminRoomsPageObject(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Menu quản trị (Report...) chỉ hiện sau khi đăng nhập thành công.
     */
    public boolean isAdminMenuDisplayed() {
        waitForElementVisible(driver, AdminRoomsPageUI.REPORT_LINK);
        return isElementDisplayed(driver, AdminRoomsPageUI.REPORT_LINK);
    }

    public HomePageObject clickToFrontPageLink() {
        waitForElementClickable(driver, AdminRoomsPageUI.FRONT_PAGE_LINK);
        clickToElement(driver, AdminRoomsPageUI.FRONT_PAGE_LINK);
        return PageGeneratorManager.getHomePage(driver);
    }

    /**
     * Đăng xuất: site xoá cookie token và chuyển về trang chủ.
     */
    public HomePageObject clickToLogoutButton() {
        waitForElementClickable(driver, AdminRoomsPageUI.LOGOUT_BUTTON);
        clickToElement(driver, AdminRoomsPageUI.LOGOUT_BUTTON);
        return PageGeneratorManager.getHomePage(driver);
    }
}
