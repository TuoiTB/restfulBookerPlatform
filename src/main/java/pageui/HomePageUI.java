package pageui;

public final class HomePageUI {
    public static final String ADMIN_LINK = "xpath=//nav//a[normalize-space()='Admin']";
    public static final String CONTACT_NAME_TEXTBOX = "id=name";
    public static final String CONTACT_EMAIL_TEXTBOX = "id=email";
    public static final String CONTACT_PHONE_TEXTBOX = "id=phone";
    public static final String CONTACT_SUBJECT_TEXTBOX = "id=subject";
    public static final String CONTACT_MESSAGE_TEXTAREA = "id=description";
    public static final String CONTACT_SUBMIT_BUTTON = "xpath=//section[@id='contact']//button[normalize-space()='Submit']";
    public static final String DYNAMIC_CONTACT_ERROR_MESSAGE_BY_TEXT =
            "xpath=//section[@id='contact']//div[contains(@class,'alert-danger')]/p[normalize-space()='%s']";
    public static final String CONTACT_SUCCESS_TITLE =
            "xpath=//section[@id='contact']//h3[starts-with(normalize-space(),'Thanks for getting in touch')]";

    private HomePageUI() {
    }
}
