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
import pageobjects.AdminLoginPageObject;
import pageobjects.AdminRoomsPageObject;
import pageobjects.HomePageObject;
import pageobjects.PageGeneratorManager;
import utilities.TestDataReader;

@Epic("Admin")
@Feature("Admin login")
public class LoginTest extends BaseTest {
    private static final String INVALID_CREDENTIALS_MESSAGE = "Invalid credentials";
    private static final String INVALID_PASSWORD = "wrong_password";
    private static final String NOT_EXIST_USERNAME = "not_exist_user";

    private WebDriver driver;
    private HomePageObject homePage;
    private AdminLoginPageObject adminLoginPage;
    private AdminRoomsPageObject adminRoomsPage;
    private String adminUsername;
    private String adminPassword;

    @Parameters({"browser", "server"})
    @BeforeClass
    public void beforeClass(String browserName, String serverName) {
        driver = getBrowserEnvironment(browserName, serverName);
        adminUsername = TestDataReader.getValue("admin.username");
        adminPassword = TestDataReader.getValue("admin.password");
        homePage = PageGeneratorManager.getHomePage(driver);
    }

    @BeforeMethod
    public void openAdminLoginPage() {
        homePage.deleteCookies(driver);
        homePage.openUrl(driver, getBaseUrl());
        adminLoginPage = homePage.clickToAdminLink();
    }

    @Test(priority = 1)
    public void loginWithEmptyData() {
        log.info("Step 01: Click to Login button");
        adminLoginPage.clickToLoginButton();

        log.info("Step 02: Verify error message is '" + INVALID_CREDENTIALS_MESSAGE + "'");
        verifyEquals(adminLoginPage.getErrorMessageText(), INVALID_CREDENTIALS_MESSAGE);
    }

    @Test(priority = 2)
    public void loginWithInvalidPassword() {
        log.info("Step 01: Input admin username: " + adminUsername);
        adminLoginPage.inputToUsername(adminUsername);

        log.info("Step 02: Input invalid password");
        adminLoginPage.inputToPassword(INVALID_PASSWORD);

        log.info("Step 03: Click to Login button");
        adminLoginPage.clickToLoginButton();

        log.info("Step 04: Verify error message is '" + INVALID_CREDENTIALS_MESSAGE + "'");
        verifyEquals(adminLoginPage.getErrorMessageText(), INVALID_CREDENTIALS_MESSAGE);
    }

    @Test(priority = 3)
    public void loginWithNotExistUsername() {
        log.info("Step 01: Input not exist username: " + NOT_EXIST_USERNAME);
        adminLoginPage.inputToUsername(NOT_EXIST_USERNAME);

        log.info("Step 02: Input admin password");
        adminLoginPage.inputToPassword(adminPassword);

        log.info("Step 03: Click to Login button");
        adminLoginPage.clickToLoginButton();

        log.info("Step 04: Verify error message is '" + INVALID_CREDENTIALS_MESSAGE + "'");
        verifyEquals(adminLoginPage.getErrorMessageText(), INVALID_CREDENTIALS_MESSAGE);
    }

    @Test(priority = 4)
    public void loginWithValidAccount() {
        log.info("Step 01: Login with admin account");
        adminRoomsPage = adminLoginPage.loginToAdmin(adminUsername, adminPassword);

        log.info("Step 02: Verify admin menu displayed");
        verifyTrue(adminRoomsPage.isAdminMenuDisplayed());
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }
}
