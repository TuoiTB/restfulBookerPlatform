package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.HomePageUI;

public class HomePageObject extends BasePage {
    private final WebDriver driver;

    public HomePageObject(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Bấm link Admin khi chưa đăng nhập: site mở form đăng nhập.
     */
    public AdminLoginPageObject clickToAdminLink() {
        waitForElementClickable(driver, HomePageUI.ADMIN_LINK);
        clickToElement(driver, HomePageUI.ADMIN_LINK);
        return PageGeneratorManager.getAdminLoginPage(driver);
    }

    /**
     * Bấm link Admin khi đã đăng nhập: site vào thẳng trang quản lý phòng.
     */
    public AdminRoomsPageObject clickToAdminLinkAsLoggedInAdmin() {
        waitForElementClickable(driver, HomePageUI.ADMIN_LINK);
        clickToElement(driver, HomePageUI.ADMIN_LINK);
        return PageGeneratorManager.getAdminRoomsPage(driver);
    }

    public void inputToContactName(String name) {
        waitForElementVisible(driver, HomePageUI.CONTACT_NAME_TEXTBOX);
        sendKeyToElement(driver, HomePageUI.CONTACT_NAME_TEXTBOX, name);
    }

    public void inputToContactEmail(String email) {
        waitForElementVisible(driver, HomePageUI.CONTACT_EMAIL_TEXTBOX);
        sendKeyToElement(driver, HomePageUI.CONTACT_EMAIL_TEXTBOX, email);
    }

    public void inputToContactPhone(String phone) {
        waitForElementVisible(driver, HomePageUI.CONTACT_PHONE_TEXTBOX);
        sendKeyToElement(driver, HomePageUI.CONTACT_PHONE_TEXTBOX, phone);
    }

    public void inputToContactSubject(String subject) {
        waitForElementVisible(driver, HomePageUI.CONTACT_SUBJECT_TEXTBOX);
        sendKeyToElement(driver, HomePageUI.CONTACT_SUBJECT_TEXTBOX, subject);
    }

    public void inputToContactMessage(String message) {
        waitForElementVisible(driver, HomePageUI.CONTACT_MESSAGE_TEXTAREA);
        sendKeyToElement(driver, HomePageUI.CONTACT_MESSAGE_TEXTAREA, message);
    }

    /**
     * Điền đủ 5 trường của form Contact. Trường nào truyền chuỗi rỗng thì để trống.
     */
    public void inputToContactForm(String name, String email, String phone, String subject, String message) {
        inputToContactName(name);
        inputToContactEmail(email);
        inputToContactPhone(phone);
        inputToContactSubject(subject);
        inputToContactMessage(message);
    }

    public void clickToContactSubmitButton() {
        waitForElementClickable(driver, HomePageUI.CONTACT_SUBMIT_BUTTON);
        scrollToElementOnCenter(driver, HomePageUI.CONTACT_SUBMIT_BUTTON);
        clickToElement(driver, HomePageUI.CONTACT_SUBMIT_BUTTON);
    }

    public boolean isContactErrorMessageDisplayed(String errorMessage) {
        waitForElementVisible(driver, HomePageUI.DYNAMIC_CONTACT_ERROR_MESSAGE_BY_TEXT, errorMessage);
        return isElementDisplayed(driver, HomePageUI.DYNAMIC_CONTACT_ERROR_MESSAGE_BY_TEXT, errorMessage);
    }

    public String getContactSuccessTitleText() {
        waitForElementVisible(driver, HomePageUI.CONTACT_SUCCESS_TITLE);
        return getElementText(driver, HomePageUI.CONTACT_SUCCESS_TITLE);
    }
}
