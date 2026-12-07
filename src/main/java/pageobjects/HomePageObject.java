package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;
import pageobjects.components.ContactFormComponent;
import pageui.HomePageUI;

public class HomePageObject extends BasePage {
    private final WebDriver driver;
    private final ContactFormComponent contactForm;

    public HomePageObject(WebDriver driver) {
        this.driver = driver;
        this.contactForm = PageGeneratorManager.getContactFormComponent(driver);
    }

    public ContactFormComponent getContactForm() {
        return contactForm;
    }

    /**
     * Bấm link Admin khi chưa đăng nhập: site mở form đăng nhập.
     */
    public AdminLoginPageObject clickToAdminLink() {
        waitForElementClickable(driver, HomePageUI.ADMIN_LINK);
        clickToElement(driver, HomePageUI.ADMIN_LINK);
        return PageGeneratorManager.getAdminLoginPage(driver);
    }

    /**
     * Bấm link Admin khi đã đăng nhập: site vào thẳng trang quản lý phòng.
     */
    public AdminRoomsPageObject clickToAdminLinkAsLoggedInAdmin() {
        waitForElementClickable(driver, HomePageUI.ADMIN_LINK);
        clickToElement(driver, HomePageUI.ADMIN_LINK);
        return PageGeneratorManager.getAdminRoomsPage(driver);
    }
}
