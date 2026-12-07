package signup;

import commons.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageobjects.DashBoardPageObject;
import pageobjects.HomePageObject;
import pageobjects.LoginPageObject;
import pageobjects.PageGeneratorManager;
import pageobjects.SignUpPageObject;
import pageobjects.YopmailPageObject;
import utilities.DataFaker;
import utilities.TestDataReader;

@Epic("Account")
@Feature("Register account")
public class SignUpFlowTest extends BaseTest {
    private static final String HOME_PAGE_URL = "https://online.iigvietnam.com/";
    private static final int NEW_ACCOUNT_COUNT = 3;

    private final DataFaker dataFaker = new DataFaker();
    private WebDriver driver;
    private HomePageObject homePage;
    private SignUpPageObject signUpPage;
    private LoginPageObject loginPage;
    private DashBoardPageObject dashBoardPage;
    private YopmailPageObject yopmailPage;
    private String fullName;
    private String phoneNumber;
    private String password;
    private String yopmailUrl;
    private Object[][] newAccountEmails;

    @Parameters({"browser", "server", "yopmail"})
    @BeforeClass
    public void beforeClass(String browserName, String serverName, String yopmailUrl) {
        driver = getBrowserEnvironment(browserName, serverName);
        this.yopmailUrl = yopmailUrl;
        fullName = dataFaker.getFullName();
        phoneNumber = getRandomPhoneNumber();
        password = TestDataReader.getValue("signup.valid.password");
        newAccountEmails = new Object[NEW_ACCOUNT_COUNT][];
        for (int i = 0; i < NEW_ACCOUNT_COUNT; i++) {
            newAccountEmails[i] = new Object[]{generateRandomEmail("signup")};
        }
    }

    @BeforeMethod
    public void openHomePage() {
        homePage = PageGeneratorManager.getHomePage(driver);
        homePage.deleteCookies(driver);
        homePage.openUrl(driver, getBaseUrl());
    }

    @DataProvider(name = "newAccountEmails")
    public Object[][] provideNewAccountEmails() {
        return newAccountEmails;
    }

    @Description("Account 01 - Register account successfully")
    @Story("Register to system")
    @Severity(SeverityLevel.CRITICAL)
    @Test(priority = 1, dataProvider = "newAccountEmails")
    public void registerWithAllValidRequiredData(String email) {
        log.info("Step 01: Click to Create account button");
        signUpPage = homePage.clickToCreateAccountButton();

        log.info("Step 02: Input to Email: " + email);
        signUpPage.inputToEmail(email);

        log.info("Step 03: Input to Full Name: " + fullName);
        signUpPage.inputToFullName(fullName);

        log.info("Step 04: Input to Phone Number: " + phoneNumber);
        signUpPage.inputToPhoneNumber(phoneNumber);

        log.info("Step 05: Input to Password and Confirm Password");
        signUpPage.inputToPassword(password);
        signUpPage.inputToConfirmPassword(password);

        log.info("Step 06: Click to Sign up button");
        signUpPage.clickToSignUpButton();

        log.info("Step 07: Verify register successfully message displayed");
        Assert.assertTrue(signUpPage.isSignUpSuccessfullyMessageDisplayed(),
                "Register successfully message is not displayed, cannot continue to confirm email");

        log.info("Step 08: Open yopmail inbox of " + email);
        yopmailPage = PageGeneratorManager.getYopmailPage(driver);
        yopmailPage.openInbox(yopmailUrl, email);

        log.info("Step 09: Click to Confirm account link in confirmation mail");
        homePage = yopmailPage.clickToConfirmAccountLink(email);

        log.info("Step 10: Verify home page is opened after confirming account");
        verifyEquals(homePage.getCurrentUrl(), HOME_PAGE_URL);
    }

    @Test(priority = 2, dataProvider = "newAccountEmails", dependsOnMethods = "registerWithAllValidRequiredData")
    public void loginSuccessfully(String email) {
        log.info("Step 01: Click to Login button on home page");
        loginPage = homePage.clickToLoginButton();

        log.info("Step 02: Login with email " + email);
        dashBoardPage = loginPage.loginToSystem(email, password);

        log.info("Step 03: Verify login successfully");
        verifyTrue(dashBoardPage.isLoginSuccessfully());

        log.info("Step 04: Verify account name is the login email");
        verifyEquals(dashBoardPage.getAccountText(), email);
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }
}
