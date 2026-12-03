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

    public static SignUpPageObject getSignUpPage(WebDriver driver) {
        return new SignUpPageObject(driver);
    }

    public static LoginPageObject getLoginPage(WebDriver driver) {
        return new LoginPageObject(driver);
    }

    public static DashBoardPageObject getDashBoardPage(WebDriver driver) {
        return new DashBoardPageObject(driver);
    }

    public static YopmailPageObject getYopmailPage(WebDriver driver) {
        return new YopmailPageObject(driver);
    }
}
