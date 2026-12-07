package pageobjects.components;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.components.ContactFormComponentUI;

/**
 * Form Contact ở trang chủ. Lấy qua {@code homePage.getContactForm()}.
 */
public class ContactFormComponent extends BasePage {
    public ContactFormComponent(WebDriver driver) {
        super(driver);
    }

    public void inputToName(String name) {
        waitForElementVisible(ContactFormComponentUI.NAME_TEXTBOX);
        sendKeyToElement(ContactFormComponentUI.NAME_TEXTBOX, name);
    }

    public void inputToEmail(String email) {
        waitForElementVisible(ContactFormComponentUI.EMAIL_TEXTBOX);
        sendKeyToElement(ContactFormComponentUI.EMAIL_TEXTBOX, email);
    }

    public void inputToPhone(String phone) {
        waitForElementVisible(ContactFormComponentUI.PHONE_TEXTBOX);
        sendKeyToElement(ContactFormComponentUI.PHONE_TEXTBOX, phone);
    }

    public void inputToSubject(String subject) {
        waitForElementVisible(ContactFormComponentUI.SUBJECT_TEXTBOX);
        sendKeyToElement(ContactFormComponentUI.SUBJECT_TEXTBOX, subject);
    }

    public void inputToMessage(String message) {
        waitForElementVisible(ContactFormComponentUI.MESSAGE_TEXTAREA);
        sendKeyToElement(ContactFormComponentUI.MESSAGE_TEXTAREA, message);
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
        waitForElementClickable(ContactFormComponentUI.SUBMIT_BUTTON);
        scrollToElementOnCenter(ContactFormComponentUI.SUBMIT_BUTTON);
        clickToElement(ContactFormComponentUI.SUBMIT_BUTTON);
    }

    public boolean isErrorMessageDisplayed(String errorMessage) {
        waitForElementVisible(ContactFormComponentUI.DYNAMIC_ERROR_MESSAGE_BY_TEXT, errorMessage);
        return isElementDisplayed(ContactFormComponentUI.DYNAMIC_ERROR_MESSAGE_BY_TEXT, errorMessage);
    }

    public String getSuccessTitleText() {
        waitForElementVisible(ContactFormComponentUI.SUCCESS_TITLE);
        return getElementText(ContactFormComponentUI.SUCCESS_TITLE);
    }
}
