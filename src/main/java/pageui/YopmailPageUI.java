package pageui;

public final class YopmailPageUI {
    public static final String EMAIL_TEXTBOX = "css=input#login";
    public static final String CHECK_INBOX_BUTTON = "css=div#refreshbut";
    public static final String REFRESH_BUTTON = "css=button#refresh";
    public static final String SENDER_NAME_LABEL = "css=div.bname";
    public static final String MAIL_CONFIRM_BUTTON = "xpath=//button[@class='lm']";
    public static final String IIG_REGISTRATION_LABEL = "xpath=//span[text()='IIG - REGISTRATION']";
    public static final String ACCOUNT_CONFIRMATION_TITLE = "xpath=//h1[contains(text(),'Account Confirmation')]";
    public static final String DYNAMIC_CONFIRM_ACCOUNT_LINK_BY_EMAIL = "xpath=//a[contains(@href, 'userName=%s')]";
    public static final String INBOX_IFRAME = "css=iframe#ifinbox";
    public static final String MAIL_IFRAME = "css=iframe#ifmail";

    private YopmailPageUI() {
    }
}
