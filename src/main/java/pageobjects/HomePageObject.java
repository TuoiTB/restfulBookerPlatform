package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageobjects.components.ContactFormComponent;
import pageobjects.components.RoomSearchComponent;
import pageui.HomePageUI;

public class HomePageObject extends BasePage {
    private final ContactFormComponent contactForm;
    private final RoomSearchComponent roomSearch;

    public HomePageObject(WebDriver driver) {
        super(driver);
        this.contactForm = PageGeneratorManager.getContactFormComponent(driver);
        this.roomSearch = PageGeneratorManager.getRoomSearchComponent(driver);
    }

    public ContactFormComponent getContactForm() {
        return contactForm;
    }

    public RoomSearchComponent getRoomSearch() {
        return roomSearch;
    }

    /**
     * Bấm link Admin khi chưa đăng nhập: site mở form đăng nhập.
     */
    public AdminLoginPageObject clickToAdminLink() {
        waitForElementClickable(HomePageUI.ADMIN_LINK);
        clickToElement(HomePageUI.ADMIN_LINK);
        return PageGeneratorManager.getAdminLoginPage(driver);
    }

    /**
     * Bấm link Admin khi đã đăng nhập: site vào thẳng trang quản lý phòng.
     */
    public AdminRoomsPageObject clickToAdminLinkAsLoggedInAdmin() {
        waitForElementClickable(HomePageUI.ADMIN_LINK);
        clickToElement(HomePageUI.ADMIN_LINK);
        return PageGeneratorManager.getAdminRoomsPage(driver);
    }
}
