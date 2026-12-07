package pageui.components;

/**
 * Locator của form Contact ở trang chủ.
 */
public final class ContactFormComponentUI {
    public static final String NAME_TEXTBOX = "id=name";
    public static final String EMAIL_TEXTBOX = "id=email";
    public static final String PHONE_TEXTBOX = "id=phone";
    public static final String SUBJECT_TEXTBOX = "id=subject";
    public static final String MESSAGE_TEXTAREA = "id=description";
    public static final String SUBMIT_BUTTON = "xpath=//section[@id='contact']//button[normalize-space()='Submit']";
    public static final String DYNAMIC_ERROR_MESSAGE_BY_TEXT =
            "xpath=//section[@id='contact']//div[contains(@class,'alert-danger')]/p[normalize-space()='%s']";
    public static final String SUCCESS_TITLE =
            "xpath=//section[@id='contact']//h3[starts-with(normalize-space(),'Thanks for getting in touch')]";

    private ContactFormComponentUI() {
    }
}
