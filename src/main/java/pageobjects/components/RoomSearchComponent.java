package pageobjects.components;

import commons.BasePage;
import commons.GlobalConstants;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import pageobjects.PageGeneratorManager;
import pageobjects.ReservationPageObject;
import pageui.components.RoomSearchComponentUI;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Form chọn ngày (Check Availability) và danh sách phòng ở trang chủ. Lấy qua {@code homePage.getRoomSearch()}.
 */
public class RoomSearchComponent extends BasePage {
    private static final DateTimeFormatter INPUT_DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public RoomSearchComponent(WebDriver driver) {
        super(driver);
    }

    public void inputToCheckInDate(LocalDate checkIn) {
        inputToDateTextbox(RoomSearchComponentUI.CHECK_IN_TEXTBOX, checkIn);
    }

    public void inputToCheckOutDate(LocalDate checkOut) {
        inputToDateTextbox(RoomSearchComponentUI.CHECK_OUT_TEXTBOX, checkOut);
    }

    /**
     * Nhập ngày, bấm Check Availability và chờ link Book now mang đúng ngày check-in và check-out mới.
     * Lưu ý: link đổi ngày ngay, còn việc lọc phòng đã kín đến sau (khoảng nửa giây) và không có tín hiệu báo xong;
     * kiểm tra phòng đã kín thì dùng {@link #isRoomUnavailable(String)}.
     */
    public void searchAvailableRooms(LocalDate checkIn, LocalDate checkOut) {
        inputToCheckInDate(checkIn);
        inputToCheckOutDate(checkOut);
        waitForElementClickable(RoomSearchComponentUI.CHECK_AVAILABILITY_BUTTON);
        scrollToElementOnCenter(RoomSearchComponentUI.CHECK_AVAILABILITY_BUTTON);
        clickToElement(RoomSearchComponentUI.CHECK_AVAILABILITY_BUTTON);
        waitForElementVisible(RoomSearchComponentUI.DYNAMIC_BOOK_NOW_LINK_BY_DATES, checkIn.toString(), checkOut.toString());
    }

    /**
     * Chờ tối đa {@link GlobalConstants#SHORT_TIMEOUT} giây để phòng biến khỏi danh sách sau khi lọc.
     * Trả về true nếu phòng đã kín (bị ẩn), false nếu hết giờ mà phòng vẫn còn. Gọi sau {@link #searchAvailableRooms}.
     */
    public boolean isRoomUnavailable(String roomName) {
        return isElementUndisplayedWithin(RoomSearchComponentUI.DYNAMIC_BOOK_NOW_LINK_BY_ROOM_NAME,
                GlobalConstants.SHORT_TIMEOUT, roomName);
    }

    public ReservationPageObject clickToBookNowLink(String roomName) {
        waitForElementClickable(RoomSearchComponentUI.DYNAMIC_BOOK_NOW_LINK_BY_ROOM_NAME, roomName);
        scrollToElementOnCenter(getDynamicLocator(RoomSearchComponentUI.DYNAMIC_BOOK_NOW_LINK_BY_ROOM_NAME, roomName));
        clickToElement(RoomSearchComponentUI.DYNAMIC_BOOK_NOW_LINK_BY_ROOM_NAME, roomName);
        return PageGeneratorManager.getReservationPage(driver);
    }

    /**
     * Gõ đè ngày, đóng lịch chọn ngày (Esc) và chờ ô hiển thị đúng ngày vừa gõ.
     */
    private void inputToDateTextbox(String locator, LocalDate date) {
        String dateText = date.format(INPUT_DATE_FORMAT);
        waitForElementVisible(locator);
        replaceTextInElement(locator, dateText);
        sendKeyboardToElement(locator, Keys.ESCAPE);
        waitForElementAttributeToBe(locator, "value", dateText);
    }
}
