package contact;

import commons.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageobjects.HomePageObject;
import pageobjects.PageGeneratorManager;
import pageobjects.components.ContactFormComponent;
import utilities.DataFaker;

@Epic("Front page")
@Feature("Contact form")
public class ContactFormTest extends BaseTest {
    private static final String SUBJECT_PREFIX = "Auto enquiry ";

    private final DataFaker dataFaker = new DataFaker();
    private WebDriver driver;
    private HomePageObject homePage;
    private ContactFormComponent contactForm;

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
        contactForm = homePage.getContactForm();
    }

    @Test(priority = 1)
    public void submitWithEmptyData() {
        log.info("Step 01: Click to Submit button of contact form");
        contactForm.clickToSubmitButton();

        log.info("Step 02: Verify required messages displayed for all fields");
        verifyTrue(contactForm.isErrorMessageDisplayed("Name may not be blank"));
        verifyTrue(contactForm.isErrorMessageDisplayed("Email may not be blank"));
        verifyTrue(contactForm.isErrorMessageDisplayed("Phone may not be blank"));
        verifyTrue(contactForm.isErrorMessageDisplayed("Subject may not be blank"));
        verifyTrue(contactForm.isErrorMessageDisplayed("Message may not be blank"));
    }

    @Test(priority = 2)
    public void submitWithAllValidData() {
        String name = dataFaker.getFullName();
        String email = dataFaker.getUniqueEmail("contact");
        String subject = SUBJECT_PREFIX + System.currentTimeMillis();

        log.info("Step 01: Input contact form: name=" + name + ", email=" + email + ", subject=" + subject);
        contactForm.inputToAllFields(name, email, dataFaker.getPhoneNumber(), subject, dataFaker.getParagraph());

        log.info("Step 02: Click to Submit button");
        contactForm.clickToSubmitButton();

        log.info("Step 03: Verify thank you message contains the sender name");
        verifyEquals(contactForm.getSuccessTitleText(), "Thanks for getting in touch " + name + "!");
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }
}
