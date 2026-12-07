package pageui.components;

/**
 * Locator của thanh menu quản trị, có trên mọi trang admin sau khi đăng nhập.
 */
public final class AdminNavComponentUI {
    public static final String REPORT_LINK = "id=reportLink";
    public static final String FRONT_PAGE_LINK = "id=frontPageLink";
    public static final String LOGOUT_BUTTON = "xpath=//nav//button[normalize-space()='Logout']";

    private AdminNavComponentUI() {
    }
}
