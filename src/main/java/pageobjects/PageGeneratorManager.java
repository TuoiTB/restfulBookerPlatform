package pageobjects;

import org.openqa.selenium.WebDriver;
import pageobjects.components.AdminNavComponent;
import pageobjects.components.ContactFormComponent;
import pageobjects.components.RoomSearchComponent;

/**
 * Nơi duy nhất tạo page object và component, để không chỗ nào phải gọi {@code new XxxPageObject(driver)}.
 */
public final class PageGeneratorManager {
    private PageGeneratorManager() {
    }

    public static HomePageObject getHomePage(WebDriver driver) {
        return new HomePageObject(driver);
    }

    public static AdminLoginPageObject getAdminLoginPage(WebDriver driver) {
        return new AdminLoginPageObject(driver);
    }

    public static AdminRoomsPageObject getAdminRoomsPage(WebDriver driver) {
        return new AdminRoomsPageObject(driver);
    }

    public static ReservationPageObject getReservationPage(WebDriver driver) {
        return new ReservationPageObject(driver);
    }

    public static AdminNavComponent getAdminNavComponent(WebDriver driver) {
        return new AdminNavComponent(driver);
    }

    public static ContactFormComponent getContactFormComponent(WebDriver driver) {
        return new ContactFormComponent(driver);
    }

    public static RoomSearchComponent getRoomSearchComponent(WebDriver driver) {
        return new RoomSearchComponent(driver);
    }
}
