package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.CommonPageUI;
import pageui.HomePageUI;

public class HomePageObject extends BasePage {
    private final WebDriver driver;

    public HomePageObject(WebDriver driver) {
        this.driver = driver;
    }

    public void clickToCreateAccountButton() {
        closePopupIfDisplayed();
        waitForElementClickable(driver, HomePageUI.CREATE_ACCOUNT_BUTTON);
        clickToElement(driver, HomePageUI.CREATE_ACCOUNT_BUTTON);
    }

    public void clickToLoginButton() {
        closePopupIfDisplayed();
        waitForElementClickable(driver, HomePageUI.LOGIN_BUTTON);
        clickToElement(driver, HomePageUI.LOGIN_BUTTON);
    }

    private void closePopupIfDisplayed() {
        if (!isElementUndisplayed(driver, CommonPageUI.POPUP_CLOSE_BUTTON)) {
            waitForElementClickable(driver, CommonPageUI.POPUP_CLOSE_BUTTON);
            clickToElement(driver, CommonPageUI.POPUP_CLOSE_BUTTON);
            waitForElementInvisible(driver, CommonPageUI.POPUP_CLOSE_BUTTON);
        }
    }
}
