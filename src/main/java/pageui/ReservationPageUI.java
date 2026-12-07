package pageui;

public final class ReservationPageUI {
    public static final String OPEN_BOOKING_FORM_BUTTON = "id=doReservation";
    public static final String FIRST_NAME_TEXTBOX = "name=firstname";
    public static final String LAST_NAME_TEXTBOX = "name=lastname";
    public static final String EMAIL_TEXTBOX = "name=email";
    public static final String PHONE_TEXTBOX = "name=phone";
    public static final String SUBMIT_RESERVATION_BUTTON =
            "xpath=//button[normalize-space()='Reserve Now' and not(@id='doReservation')]";
    public static final String DYNAMIC_ERROR_MESSAGE_BY_TEXT =
            "xpath=//div[contains(@class,'alert-danger')]//li[normalize-space()='%s']";
    public static final String BOOKING_CONFIRMED_TITLE = "xpath=//h2[normalize-space()='Booking Confirmed']";
    public static final String DYNAMIC_CONFIRMED_DATES_BY_TEXT =
            "xpath=//h2[normalize-space()='Booking Confirmed']/following-sibling::p[normalize-space()='%s']";
    public static final String HOME_LINK = "xpath=//nav//a[normalize-space()='Shady Meadows B&B']";

    private ReservationPageUI() {
    }
}
