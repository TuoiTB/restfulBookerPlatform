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
import utilities.DataFaker;

@Epic("Front page")
@Feature("Contact form")
public class ContactFormTest extends BaseTest {
    private static final String SUBJECT_PREFIX = "Auto enquiry ";

    private final DataFaker dataFaker = new DataFaker();
    private WebDriver driver;
    private HomePageObject homePage;

    @Parameters({"browser", "server"})
    @BeforeClass
    public void beforeClass(String browserName, String serverName) {
        driver = getBrowserEnvironment(browserName, serverName);
        homePage = PageGeneratorManager.getHomePage(driver);
    }

    @BeforeMethod
    public void openHomePage() {
        homePage.deleteCookies(driver);
        homePage.openUrl(driver, getBaseUrl());
    }

    @Test(priority = 1)
    public void submitWithEmptyData() {
        log.info("Step 01: Click to Submit button of contact form");
        homePage.clickToContactSubmitButton();

        log.info("Step 02: Verify required messages displayed for all fields");
        verifyTrue(homePage.isContactErrorMessageDisplayed("Name may not be blank"));
        verifyTrue(homePage.isContactErrorMessageDisplayed("Email may not be blank"));
        verifyTrue(homePage.isContactErrorMessageDisplayed("Phone may not be blank"));
        verifyTrue(homePage.isContactErrorMessageDisplayed("Subject may not be blank"));
        verifyTrue(homePage.isContactErrorMessageDisplayed("Message may not be blank"));
    }

    @Test(priority = 2)
    public void submitWithAllValidData() {
        String name = dataFaker.getFullName();
        String email = generateRandomEmail("contact");
        String subject = SUBJECT_PREFIX + System.currentTimeMillis();

        log.info("Step 01: Input contact form: name=" + name + ", email=" + email + ", subject=" + subject);
        homePage.inputToContactForm(name, email, getRandomPhoneNumber(), subject, dataFaker.getParagraph());

        log.info("Step 02: Click to Submit button");
        homePage.clickToContactSubmitButton();

        log.info("Step 03: Verify thank you message contains the sender name");
        verifyEquals(homePage.getContactSuccessTitleText(), "Thanks for getting in touch " + name + "!");
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }
}
