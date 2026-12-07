package login;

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
    private static final String EMPTY = "";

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
    }

    @BeforeMethod
    public void openAdminLoginPage() {
        deleteAllCookies();
        openUrl(getBaseUrl());
        homePage = PageGeneratorManager.getHomePage(driver);
        adminLoginPage = homePage.clickToAdminLink();
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] provideInvalidCredentials() {
        return new Object[][]{
                {"emptyData", EMPTY, EMPTY},
                {"onlyUsername", adminUsername, EMPTY},
                {"onlyPassword", EMPTY, adminPassword},
                {"invalidPassword", adminUsername, INVALID_PASSWORD},
                {"notExistUsername", NOT_EXIST_USERNAME, adminPassword},
                {"uppercaseUsername", adminUsername.toUpperCase(), adminPassword},
                {"uppercasePassword", adminUsername, adminPassword.toUpperCase()}
        };
    }

    @Test(priority = 1, dataProvider = "invalidCredentials")
    public void loginWithInvalidCredentials(String caseName, String username, String password) {
        log.info("Step 01: [" + caseName + "] Input username: '" + username + "'");
        adminLoginPage.inputToUsername(username);

        log.info("Step 02: [" + caseName + "] Input password");
        adminLoginPage.inputToPassword(password);

        log.info("Step 03: [" + caseName + "] Click to Login button");
        adminLoginPage.clickToLoginButton();

        log.info("Step 04: [" + caseName + "] Verify error message is '" + INVALID_CREDENTIALS_MESSAGE + "'");
        verifyEquals(adminLoginPage.getErrorMessageText(), INVALID_CREDENTIALS_MESSAGE);
    }

    @Test(priority = 2)
    public void loginWithValidAccount() {
        log.info("Step 01: Login with admin account");
        adminRoomsPage = adminLoginPage.loginToAdmin(adminUsername, adminPassword);

        log.info("Step 02: Verify admin menu displayed");
        verifyTrue(adminRoomsPage.getAdminNav().isDisplayed());
    }

    @Test(priority = 3)
    public void keepLoginWhenReopenAdminPage() {
        log.info("Step 01: Login with admin account");
        adminRoomsPage = adminLoginPage.loginToAdmin(adminUsername, adminPassword);
        Assert.assertTrue(adminRoomsPage.getAdminNav().isDisplayed(), "Cannot login, cannot check the login session");

        log.info("Step 02: Go to front page");
        homePage = adminRoomsPage.getAdminNav().clickToFrontPageLink();

        log.info("Step 03: Click to Admin link again");
        adminRoomsPage = homePage.clickToAdminLinkAsLoggedInAdmin();

        log.info("Step 04: Verify admin menu displayed without login again");
        verifyTrue(adminRoomsPage.getAdminNav().isDisplayed());
    }

    @Test(priority = 4)
    public void logoutFromAdmin() {
        log.info("Step 01: Login with admin account");
        adminRoomsPage = adminLoginPage.loginToAdmin(adminUsername, adminPassword);
        Assert.assertTrue(adminRoomsPage.getAdminNav().isDisplayed(), "Cannot login, cannot test logout");

        log.info("Step 02: Click to Logout button");
        homePage = adminRoomsPage.getAdminNav().clickToLogoutButton();

        log.info("Step 03: Click to Admin link on front page");
        adminLoginPage = homePage.clickToAdminLink();

        log.info("Step 04: Verify login form displayed (session is cleared)");
        verifyTrue(adminLoginPage.isLoginFormDisplayed());
    }

    @Test(priority = 5)
    public void openAdminRoomsPageWithoutLogin() {
        log.info("Step 01: Open admin rooms page URL without login");
        adminLoginPage = adminLoginPage.openAdminRoomsPageWithoutLogin(getBaseUrl());

        log.info("Step 02: Verify login form displayed");
        verifyTrue(adminLoginPage.isLoginFormDisplayed());
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }
}
