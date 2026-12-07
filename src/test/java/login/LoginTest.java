package login;

import commons.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageobjects.DashBoardPageObject;
import pageobjects.HomePageObject;
import pageobjects.LoginPageObject;
import pageobjects.PageGeneratorManager;
import utilities.TestDataReader;

@Epic("Account")
@Feature("Login")
public class LoginTest extends BaseTest {
    private static final String INVALID_EMAIL = "email.test";
    private static final String INVALID_PASSWORD = "1233";

    private WebDriver driver;
    private HomePageObject homePage;
    private LoginPageObject loginPage;
    private DashBoardPageObject dashBoardPage;

    @Parameters({"browser", "server"})
    @BeforeClass
    public void beforeClass(String browserName, String serverName) {
        driver = getBrowserEnvironment(browserName, serverName);
        homePage = PageGeneratorManager.getHomePage(driver);
    }

    @BeforeMethod
    public void openLoginForm() {
        homePage.deleteCookies(driver);
        homePage.openUrl(driver, getBaseUrl());
        loginPage = homePage.clickToLoginButton();
    }

    @Test(priority = 1)
    public void loginWithEmptyData() {
        log.info("Step 01: Click to Login button");
        loginPage.clickToLoginButton();

        log.info("Step 02: Verify email error message displayed");
        verifyTrue(loginPage.isEmailErrorMessageDisplayed());
    }

    @Test(priority = 2)
    public void loginWithInvalidEmail() {
        log.info("Step 01: Input invalid email: " + INVALID_EMAIL);
        loginPage.inputToEmail(INVALID_EMAIL);

        log.info("Step 02: Click to Login button");
        loginPage.clickToLoginButton();

        log.info("Step 03: Verify email error message displayed");
        verifyTrue(loginPage.isEmailErrorMessageDisplayed());
    }

    @Test(priority = 3)
    public void loginWithEmailNotRegister() {
        String notRegisteredEmail = generateRandomEmail("login");
        log.info("Step 01: Input not registered email: " + notRegisteredEmail);
        loginPage.inputToEmail(notRegisteredEmail);

        log.info("Step 02: Click to Login button");
        loginPage.clickToLoginButton();

        log.info("Step 03: Verify login error message displayed");
        verifyTrue(loginPage.isLoginErrorMessageDisplayed());
    }

    @Test(priority = 4)
    public void loginWithExistEmailAndBlankPassword() {
        log.info("Step 01: Input registered email");
        loginPage.inputToEmail(TestDataReader.getValue("login.email"));

        log.info("Step 02: Click to Login button");
        loginPage.clickToLoginButton();

        log.info("Step 03: Verify login error message displayed");
        verifyTrue(loginPage.isLoginErrorMessageDisplayed());
    }

    @Test(priority = 5)
    public void loginWithExistEmailAndInvalidPassword() {
        log.info("Step 01: Input registered email");
        loginPage.inputToEmail(TestDataReader.getValue("login.email"));

        log.info("Step 02: Input invalid password");
        loginPage.inputToPassword(INVALID_PASSWORD);

        log.info("Step 03: Click to Login button");
        loginPage.clickToLoginButton();

        log.info("Step 04: Verify login error message displayed");
        verifyTrue(loginPage.isLoginErrorMessageDisplayed());
    }

    @Test(priority = 6)
    public void loginWithValidEmailAndPassword() {
        log.info("Step 01: Login with registered email and valid password");
        dashBoardPage = loginPage.loginToSystem(TestDataReader.getValue("login.email"),
                TestDataReader.getValue("login.password"));

        log.info("Step 02: Verify login successfully");
        verifyTrue(dashBoardPage.isLoginSuccessfully());
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }
}
