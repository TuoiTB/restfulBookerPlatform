package pageobjects.components;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.components.ContactFormComponentUI;

/**
 * Form Contact ở trang chủ. Lấy qua {@code homePage.getContactForm()}.
 */
public class ContactFormComponent extends BasePage {
    private final WebDriver driver;

    public ContactFormComponent(WebDriver driver) {
        this.driver = driver;
    }

    public void inputToName(String name) {
        waitForElementVisible(driver, ContactFormComponentUI.NAME_TEXTBOX);
        sendKeyToElement(driver, ContactFormComponentUI.NAME_TEXTBOX, name);
    }

    public void inputToEmail(String email) {
        waitForElementVisible(driver, ContactFormComponentUI.EMAIL_TEXTBOX);
        sendKeyToElement(driver, ContactFormComponentUI.EMAIL_TEXTBOX, email);
    }

    public void inputToPhone(String phone) {
        waitForElementVisible(driver, ContactFormComponentUI.PHONE_TEXTBOX);
        sendKeyToElement(driver, ContactFormComponentUI.PHONE_TEXTBOX, phone);
    }

    public void inputToSubject(String subject) {
        waitForElementVisible(driver, ContactFormComponentUI.SUBJECT_TEXTBOX);
        sendKeyToElement(driver, ContactFormComponentUI.SUBJECT_TEXTBOX, subject);
    }

    public void inputToMessage(String message) {
        waitForElementVisible(driver, ContactFormComponentUI.MESSAGE_TEXTAREA);
        sendKeyToElement(driver, ContactFormComponentUI.MESSAGE_TEXTAREA, message);
    }

    /**
     * Điền đủ 5 trường. Trường nào truyền chuỗi rỗng thì để trống.
     */
    public void inputToAllFields(String name, String email, String phone, String subject, String message) {
        inputToName(name);
        inputToEmail(email);
        inputToPhone(phone);
        inputToSubject(subject);
        inputToMessage(message);
    }

    public void clickToSubmitButton() {
        waitForElementClickable(driver, ContactFormComponentUI.SUBMIT_BUTTON);
        scrollToElementOnCenter(driver, ContactFormComponentUI.SUBMIT_BUTTON);
        clickToElement(driver, ContactFormComponentUI.SUBMIT_BUTTON);
    }

    public boolean isErrorMessageDisplayed(String errorMessage) {
        waitForElementVisible(driver, ContactFormComponentUI.DYNAMIC_ERROR_MESSAGE_BY_TEXT, errorMessage);
        return isElementDisplayed(driver, ContactFormComponentUI.DYNAMIC_ERROR_MESSAGE_BY_TEXT, errorMessage);
    }

    public String getSuccessTitleText() {
        waitForElementVisible(driver, ContactFormComponentUI.SUCCESS_TITLE);
        return getElementText(driver, ContactFormComponentUI.SUCCESS_TITLE);
    }
}
