package pageui.components;

/**
 * Locator của form chọn ngày (Check Availability) và danh sách phòng (Our Rooms) ở trang chủ.
 */
public final class RoomSearchComponentUI {
    public static final String CHECK_IN_TEXTBOX = "xpath=//label[normalize-space()='Check In']/following-sibling::div//input";
    public static final String CHECK_OUT_TEXTBOX = "xpath=//label[normalize-space()='Check Out']/following-sibling::div//input";
    public static final String CHECK_AVAILABILITY_BUTTON = "xpath=//button[normalize-space()='Check Availability']";
    public static final String DYNAMIC_BOOK_NOW_LINK_BY_DATES =
            "xpath=//a[normalize-space()='Book now'][contains(@href,'checkin=%s&checkout=%s')]";
    public static final String DYNAMIC_BOOK_NOW_LINK_BY_ROOM_NAME =
            "xpath=//div[contains(@class,'room-card')][.//h5[normalize-space()='%s']]//a[normalize-space()='Book now']";

    private RoomSearchComponentUI() {
    }
}
