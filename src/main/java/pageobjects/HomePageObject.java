package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.HomePageUI;

public class HomePageObject extends BasePage {
    private final WebDriver driver;

    public HomePageObject(WebDriver driver) {
        this.driver = driver;
    }

    public SignUpPageObject clickToCreateAccountButton() {
        closePopupIfDisplayed(driver);
        waitForElementClickable(driver, HomePageUI.CREATE_ACCOUNT_BUTTON);
        clickToElement(driver, HomePageUI.CREATE_ACCOUNT_BUTTON);
        return PageGeneratorManager.getSignUpPage(driver);
    }

    public LoginPageObject clickToLoginButton() {
        closePopupIfDisplayed(driver);
        waitForElementClickable(driver, HomePageUI.LOGIN_BUTTON);
        clickToElement(driver, HomePageUI.LOGIN_BUTTON);
        return PageGeneratorManager.getLoginPage(driver);
    }

    public String getCurrentUrl() {
        waitForPageLoaded(driver);
        return getPageUrl(driver);
    }
}
