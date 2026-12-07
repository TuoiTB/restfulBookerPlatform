package pageui;

public final class SignUpPageUI {
    public static final String SIGN_UP_BUTTON = "xpath=//span[contains(text(),'Sign up now')]";
    public static final String SIGN_UP_SUCCESSFULLY_MESSAGE = "xpath=//div[starts-with(text(),'Your account has been successfully created!')]";
    public static final String DYNAMIC_REQUIRED_MESSAGE_BY_FIELD_NAME = "xpath=//span[text()='%s is required.']";
    public static final String EMAIL_TEXTBOX = "id=registration-email";
    public static final String FULL_NAME_TEXTBOX = "id=registration-fullname";
    public static final String PHONE_NUMBER_TEXTBOX = "id=registration-phone";
    public static final String PASSWORD_TEXTBOX = "id=registration-new-password";
    public static final String CONFIRM_PASSWORD_TEXTBOX = "id=registration-re-password";
    public static final String EMAIL_ERROR_MESSAGE = "id=registration-email-error";
    public static final String EMAIL_EXISTED_MESSAGE = "xpath=//div[text()='The account already exists.']";
    public static final String PASSWORD_ERROR_MESSAGE = "id=registration-new-password-error";
    public static final String CONFIRM_PASSWORD_ERROR_MESSAGE = "id=registration-re-password-error";

    private SignUpPageUI() {
    }
}
