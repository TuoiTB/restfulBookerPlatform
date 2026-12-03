package pageui;

public final class LoginPageUI {
    public static final String EMAIL_TEXTBOX = "css=input#curent-username";
    public static final String PASSWORD_TEXTBOX = "css=input#curent-password";
    public static final String LOGIN_LINK = "xpath=//button[@data-bs-target='#loginModal']";
    public static final String LOGIN_BUTTON = "css=button#LoginBtn";
    public static final String EMAIL_NOT_VERIFIED_MESSAGE = "xpath=//button[@id='ResendVerifiedCode']/parent::div";
    public static final String EMAIL_ERROR_MESSAGE = "css=span#Email-error";
    public static final String LOGIN_ERROR_MESSAGE = "xpath=//div[@class='message-error validation-summary-errors']";

    private LoginPageUI() {
    }
}
