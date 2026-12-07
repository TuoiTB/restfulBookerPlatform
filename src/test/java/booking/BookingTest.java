package booking;

import commons.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageobjects.HomePageObject;
import pageobjects.PageGeneratorManager;
import pageobjects.ReservationPageObject;
import pageobjects.components.RoomSearchComponent;
import utilities.DataFaker;

import java.time.LocalDate;

@Epic("Front page")
@Feature("Room booking")
public class BookingTest extends BaseTest {
    private static final String ROOM_NAME = "Single";
    private static final int NIGHTS = 2;
    private static final String GUEST_FIRST_NAME = "Auto";
    private static final String GUEST_LAST_NAME = "Booker";
    private static final String VALID_PHONE = "09620651234";
    private static final String VALID_EMAIL = "auto_booking@test.com";

    private final DataFaker dataFaker = new DataFaker();
    private WebDriver driver;
    private HomePageObject homePage;
    private RoomSearchComponent roomSearch;
    private ReservationPageObject reservationPage;

    @Parameters({"browser", "server"})
    @BeforeClass
    public void beforeClass(String browserName, String serverName) {
        driver = getBrowserEnvironment(browserName, serverName);
    }

    @BeforeMethod
    public void openHomePage() {
        deleteAllCookies();
        openUrl(getBaseUrl());
        homePage = PageGeneratorManager.getHomePage(driver);
        roomSearch = homePage.getRoomSearch();
    }

    @Test(priority = 1)
    public void bookRoomWithValidData() {
        LocalDate checkIn = dataFaker.getFutureDate();
        LocalDate checkOut = checkIn.plusDays(NIGHTS);
        String email = dataFaker.getUniqueEmail("booking");

        log.info("Step 01: Search available rooms from " + checkIn + " to " + checkOut);
        roomSearch.searchAvailableRooms(checkIn, checkOut);

        log.info("Step 02: Click to Book now of " + ROOM_NAME + " room");
        reservationPage = roomSearch.clickToBookNowLink(ROOM_NAME);

        log.info("Step 03: Click to Reserve Now to open booking form");
        reservationPage.clickToOpenBookingFormButton();

        log.info("Step 04: Input guest info: " + GUEST_FIRST_NAME + " " + GUEST_LAST_NAME + ", " + email);
        reservationPage.inputToBookingForm(GUEST_FIRST_NAME, GUEST_LAST_NAME, email, dataFaker.getPhoneNumber());

        log.info("Step 05: Click to Reserve Now to submit booking");
        reservationPage.clickToSubmitReservationButton();

        log.info("Step 06: Verify booking confirmed message displayed");
        verifyTrue(reservationPage.isBookingConfirmedDisplayed());

        log.info("Step 07: Verify confirmed dates are " + checkIn + " - " + checkOut);
        verifyTrue(reservationPage.isConfirmedDatesDisplayed(checkIn + " - " + checkOut));
    }

    @Test(priority = 2)
    public void bookedRoomIsNotAvailableForSameDates() {
        LocalDate checkIn = dataFaker.getFutureDate();
        LocalDate checkOut = checkIn.plusDays(NIGHTS);

        log.info("Step 01: Book " + ROOM_NAME + " room from " + checkIn + " to " + checkOut);
        roomSearch.searchAvailableRooms(checkIn, checkOut);
        reservationPage = roomSearch.clickToBookNowLink(ROOM_NAME);
        reservationPage.bookRoom(GUEST_FIRST_NAME, GUEST_LAST_NAME, dataFaker.getUniqueEmail("booking"),
                dataFaker.getPhoneNumber());
        Assert.assertTrue(reservationPage.isBookingConfirmedDisplayed(),
                "Booking failed (the random dates may already be booked by someone else), cannot check availability");

        log.info("Step 02: Go back to home page");
        homePage = reservationPage.clickToHomeLink();
        roomSearch = homePage.getRoomSearch();

        log.info("Step 03: Search available rooms for the same dates");
        roomSearch.searchAvailableRooms(checkIn, checkOut);

        log.info("Step 04: Verify " + ROOM_NAME + " room is removed from the available list");
        verifyTrue(roomSearch.isRoomUnavailable(ROOM_NAME));
    }

    @Test(priority = 3)
    public void bookWithEmptyData() {
        log.info("Step 01: Click to Book now of " + ROOM_NAME + " room");
        reservationPage = roomSearch.clickToBookNowLink(ROOM_NAME);

        log.info("Step 02: Click to Reserve Now to open booking form");
        reservationPage.clickToOpenBookingFormButton();

        log.info("Step 03: Click to Reserve Now to submit empty form");
        reservationPage.clickToSubmitReservationButton();

        log.info("Step 04: Verify required messages displayed");
        verifyTrue(reservationPage.isErrorMessageDisplayed("Firstname should not be blank"));
        verifyTrue(reservationPage.isErrorMessageDisplayed("Lastname should not be blank"));
        verifyTrue(reservationPage.isErrorMessageDisplayed("must not be empty"));
    }

    @DataProvider(name = "invalidGuestData")
    public Object[][] provideInvalidGuestData() {
        return new Object[][]{
                {"firstNameTooShort", "Al", GUEST_LAST_NAME, VALID_EMAIL, VALID_PHONE, "size must be between 3 and 18"},
                {"lastNameTooShort", GUEST_FIRST_NAME, "Bo", VALID_EMAIL, VALID_PHONE, "size must be between 3 and 30"},
                {"invalidEmail", GUEST_FIRST_NAME, GUEST_LAST_NAME, "auto.booking", VALID_PHONE,
                        "must be a well-formed email address"},
                {"phoneTooShort", GUEST_FIRST_NAME, GUEST_LAST_NAME, VALID_EMAIL, "0123", "size must be between 11 and 21"}
        };
    }

    @Test(priority = 4, dataProvider = "invalidGuestData")
    public void bookWithInvalidData(String caseName, String firstName, String lastName, String email, String phone,
                                    String expectedError) {
        log.info("Step 01: [" + caseName + "] Click to Book now of " + ROOM_NAME + " room");
        reservationPage = roomSearch.clickToBookNowLink(ROOM_NAME);

        log.info("Step 02: [" + caseName + "] Book with: " + firstName + ", " + lastName + ", " + email + ", " + phone);
        reservationPage.bookRoom(firstName, lastName, email, phone);

        log.info("Step 03: [" + caseName + "] Verify error message '" + expectedError + "' displayed");
        verifyTrue(reservationPage.isErrorMessageDisplayed(expectedError));
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }
}
