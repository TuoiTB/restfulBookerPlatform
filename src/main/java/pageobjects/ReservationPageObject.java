package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageui.ReservationPageUI;

/**
 * Trang đặt phòng (/reservation/{roomId}?checkin=...&checkout=...).
 */
public class ReservationPageObject extends BasePage {
    public ReservationPageObject(WebDriver driver) {
        super(driver);
    }

    /**
     * Bấm nút Reserve Now đầu tiên để hiện form nhập thông tin khách.
     */
    public void clickToOpenBookingFormButton() {
        waitForElementClickable(ReservationPageUI.OPEN_BOOKING_FORM_BUTTON);
        scrollToElementOnCenter(ReservationPageUI.OPEN_BOOKING_FORM_BUTTON);
        clickToElement(ReservationPageUI.OPEN_BOOKING_FORM_BUTTON);
    }

    public void inputToFirstName(String firstName) {
        waitForElementVisible(ReservationPageUI.FIRST_NAME_TEXTBOX);
        sendKeyToElement(ReservationPageUI.FIRST_NAME_TEXTBOX, firstName);
    }

    public void inputToLastName(String lastName) {
        waitForElementVisible(ReservationPageUI.LAST_NAME_TEXTBOX);
        sendKeyToElement(ReservationPageUI.LAST_NAME_TEXTBOX, lastName);
    }

    public void inputToEmail(String email) {
        waitForElementVisible(ReservationPageUI.EMAIL_TEXTBOX);
        sendKeyToElement(ReservationPageUI.EMAIL_TEXTBOX, email);
    }

    public void inputToPhone(String phone) {
        waitForElementVisible(ReservationPageUI.PHONE_TEXTBOX);
        sendKeyToElement(ReservationPageUI.PHONE_TEXTBOX, phone);
    }

    /**
     * Điền đủ 4 trường của khách. Trường nào truyền chuỗi rỗng thì để trống.
     */
    public void inputToBookingForm(String firstName, String lastName, String email, String phone) {
        inputToFirstName(firstName);
        inputToLastName(lastName);
        inputToEmail(email);
        inputToPhone(phone);
    }

    /**
     * Bấm Reserve Now của form để gửi đặt phòng. Trang không chuyển đi: kết quả hiện ngay trên trang.
     */
    public void clickToSubmitReservationButton() {
        waitForElementClickable(ReservationPageUI.SUBMIT_RESERVATION_BUTTON);
        scrollToElementOnCenter(ReservationPageUI.SUBMIT_RESERVATION_BUTTON);
        clickToElement(ReservationPageUI.SUBMIT_RESERVATION_BUTTON);
    }

    /**
     * Mở form, điền thông tin khách và gửi đặt phòng.
     */
    public void bookRoom(String firstName, String lastName, String email, String phone) {
        clickToOpenBookingFormButton();
        inputToBookingForm(firstName, lastName, email, phone);
        clickToSubmitReservationButton();
    }

    public boolean isErrorMessageDisplayed(String errorMessage) {
        return isElementDisplayedAfterWaiting(ReservationPageUI.DYNAMIC_ERROR_MESSAGE_BY_TEXT, errorMessage);
    }

    public boolean isBookingConfirmedDisplayed() {
        return isElementDisplayedAfterWaiting(ReservationPageUI.BOOKING_CONFIRMED_TITLE);
    }

    /**
     * Khoảng ngày trên thông báo xác nhận có dạng "yyyy-MM-dd - yyyy-MM-dd".
     */
    public boolean isConfirmedDatesDisplayed(String expectedDates) {
        return isElementDisplayedAfterWaiting(ReservationPageUI.DYNAMIC_CONFIRMED_DATES_BY_TEXT, expectedDates);
    }

    public HomePageObject clickToHomeLink() {
        waitForElementClickable(ReservationPageUI.HOME_LINK);
        clickToElement(ReservationPageUI.HOME_LINK);
        return PageGeneratorManager.getHomePage(driver);
    }
}
