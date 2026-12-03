package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.DashBoardPageUI;

public class DashBoardPageObject extends BasePage {
    private final WebDriver driver;

    public DashBoardPageObject(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoginSuccessfully() {
        waitForElementVisible(driver, DashBoardPageUI.MY_ACCOUNT_LINK);
        return isElementDisplayed(driver, DashBoardPageUI.MY_ACCOUNT_LINK);
    }

    public String getAccountText() {
        waitForElementVisible(driver, DashBoardPageUI.MY_ACCOUNT_LINK);
        return getElementText(driver, DashBoardPageUI.MY_ACCOUNT_LINK);
    }
}
