package pageui;

public final class LoginPageUI {
    public static final String EMAIL_TEXTBOX = "id=curent-username";
    public static final String PASSWORD_TEXTBOX = "id=curent-password";
    public static final String LOGIN_BUTTON = "id=LoginBtn";
    public static final String EMAIL_NOT_VERIFIED_MESSAGE = "xpath=//button[@id='ResendVerifiedCode']/parent::div";
    public static final String EMAIL_ERROR_MESSAGE = "id=Email-error";
    public static final String LOGIN_ERROR_MESSAGE = "xpath=//div[@class='message-error validation-summary-errors']";

    private LoginPageUI() {
    }
}
