package pageobjects;

import org.openqa.selenium.WebDriver;

/**
 * Nơi duy nhất tạo page object, để test không phải gọi {@code new XxxPageObject(driver)}.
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
}
