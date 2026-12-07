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
}
