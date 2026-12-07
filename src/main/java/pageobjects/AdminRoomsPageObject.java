package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageobjects.components.AdminNavComponent;

/**
 * Trang quản lý phòng (/admin/rooms), trang đầu tiên sau khi đăng nhập admin.
 */
public class AdminRoomsPageObject extends BasePage {
    private final AdminNavComponent adminNav;

    public AdminRoomsPageObject(WebDriver driver) {
        super(driver);
        this.adminNav = PageGeneratorManager.getAdminNavComponent(driver);
    }

    public AdminNavComponent getAdminNav() {
        return adminNav;
    }
}
