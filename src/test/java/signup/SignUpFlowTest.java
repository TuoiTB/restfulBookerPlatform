package signup;

import commons.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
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

@Epic("Account")
@Feature("Register account")
public class SignUpFlowTest extends BaseTest {
    public static final String PASSWORD = "Tt@12345678";
    private static final String HOME_PAGE_URL = "https://online.iigvietnam.com/";
    private static final String RANDOM_EMAIL_1 = generateRandomEmail();
    private static final String RANDOM_EMAIL_2 = generateRandomEmail();
    private static final String RANDOM_EMAIL_3 = generateRandomEmail();

    private static String registeredEmail;

    private final DataFaker dataFaker = new DataFaker();
    private WebDriver driver;
    private HomePageObject homePage;
    private SignUpPageObject signUpPage;
    private LoginPageObject loginPage;
    private DashBoardPageObject dashBoardPage;
    private YopmailPageObject yopmailPage;
    private String fullName;
    private String phoneNumber;
    private String yopmailUrl;
    private String productUrl;

    /**
     * Email đã đăng ký thành công gần nhất. Trả về null nếu class này chưa chạy.
     */
    public static String getRegisteredEmail() {
        return registeredEmail;
    }

    @Parameters({"browser", "server", "yopmail", "productLink"})
    @BeforeClass
    public void beforeClass(String browserName, String serverName, String yopmailUrl, String productUrl) {
        driver = getBrowserEnvironment(browserName, serverName);
        fullName = dataFaker.getFullName();
        phoneNumber = getRandomPhoneNumber();
        this.yopmailUrl = yopmailUrl;
        this.productUrl = productUrl;
    }

    @DataProvider(name = "testData")
    public Object[][] provideData() {
        return new Object[][]{
                {RANDOM_EMAIL_1, PASSWORD},
                {RANDOM_EMAIL_2, PASSWORD},
                {RANDOM_EMAIL_3, PASSWORD}
        };
    }

    @Description("Account 01 - Register account successfully")
    @Story("Register to system")
    @Severity(SeverityLevel.CRITICAL)
    @Test(priority = 1, dataProvider = "testData")
    public void registerWithAllValidRequiredData(String email, String password) {
        log.info("Step 01: Open yopmail inbox of " + email);
        yopmailPage = PageGeneratorManager.getYopmailPage(driver);
        yopmailPage.openUrl(driver, yopmailUrl);
        yopmailPage.inputToEmail(email);
        yopmailPage.clickToCheckInboxButton();

        log.info("Step 02: Open home page and click Create account");
        yopmailPage.openUrl(driver, productUrl);
        homePage = PageGeneratorManager.getHomePage(driver);
        homePage.sleepInSecond(3);
        homePage.clickToCreateAccountButton();
        signUpPage = PageGeneratorManager.getSignUpPage(driver);

        log.info("Step 03: Input to Email");
        signUpPage.inputToEmail(email);

        log.info("Step 04: Input to Full Name");
        signUpPage.inputToFullName(fullName);

        log.info("Step 05: Input to Phone Number");
        signUpPage.inputToPhoneNumber(phoneNumber);

        log.info("Step 06: Input to Password");
        signUpPage.inputToPassword(password);

        log.info("Step 07: Input to Confirm Password");
        signUpPage.inputToConfirmPassword(password);

        log.info("Step 08: Click to Sign up button");
        signUpPage.clickToSignUpButton();

        log.info("Step 09: Verify register successfully message");
        verifyTrue(signUpPage.isSignUpSuccessfullyMessageDisplayed());

        log.info("Step 10: Switch to yopmail");
        signUpPage.openUrl(driver, yopmailUrl);
        yopmailPage = PageGeneratorManager.getYopmailPage(driver);

        log.info("Step 11: Refresh inbox");
        yopmailPage.clickToCheckInboxButton();
        yopmailPage.sleepInSecond(5);
        yopmailPage.clickToRefreshButton();

        log.info("Step 12: Click to Confirm account link");
        yopmailPage.sleepInSecond(5);
        yopmailPage.clickToConfirmAccountLink(email);
        yopmailPage.sleepInSecond(2);

        log.info("Step 13: Switch to home page tab");
        yopmailPage.switchToWindowByTitle(driver, HOME_PAGE_URL);

        log.info("Step 14: Verify current url");
        verifyEquals(yopmailPage.getPageUrl(driver), HOME_PAGE_URL);
        registeredEmail = email;
        log.info("Registered email: " + email);
    }

    @Test(priority = 2, dataProvider = "testData")
    public void loginSuccessfully(String email, String password) {
        log.info("Step 01: Open home page and click Login link");
        loginPage = PageGeneratorManager.getLoginPage(driver);
        loginPage.openUrl(driver, productUrl);
        loginPage.sleepInSecond(3);
        loginPage.clickToLoginLink();

        log.info("Step 02: Input to Email");
        loginPage.inputToEmail(email);

        log.info("Step 03: Input to Password");
        loginPage.inputToPassword(password);

        log.info("Step 04: Click to Login button");
        loginPage.clickToLoginButton();

        log.info("Step 05: Verify login successfully");
        dashBoardPage = PageGeneratorManager.getDashBoardPage(driver);
        verifyTrue(dashBoardPage.isLoginSuccessfully());
        verifyEquals(dashBoardPage.getAccountText(), email);
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }
}
