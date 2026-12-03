package login;

import commons.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.openqa.selenium.WebDriver;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageobjects.DashBoardPageObject;
import pageobjects.HomePageObject;
import pageobjects.LoginPageObject;
import pageobjects.PageGeneratorManager;
import signup.SignUpFlowTest;

@Epic("Account")
@Feature("Login")
public class LoginTest extends BaseTest {
    private WebDriver driver;
    private HomePageObject homePage;
    private LoginPageObject loginPage;
    private DashBoardPageObject dashBoardPage;

    @Parameters({"browser", "server"})
    @BeforeClass
    public void beforeClass(String browserName, String serverName) {
        driver = getBrowserEnvironment(browserName, serverName);
        homePage = PageGeneratorManager.getHomePage(driver);
        homePage.clickToLoginButton();
        loginPage = PageGeneratorManager.getLoginPage(driver);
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
        log.info("Step 01: Refresh page and input invalid email");
        loginPage.refreshCurrentPage(driver);
        loginPage.inputToEmail("email.test");

        log.info("Step 02: Click to Login button");
        loginPage.clickToLoginButton();

        log.info("Step 03: Verify email error message displayed");
        verifyTrue(loginPage.isEmailErrorMessageDisplayed());
    }

    @Test(priority = 3)
    public void loginWithEmailNotRegister() {
        log.info("Step 01: Refresh page and input not registered email");
        loginPage.refreshCurrentPage(driver);
        loginPage.inputToEmail("email@test.com");

        log.info("Step 02: Click to Login button");
        loginPage.clickToLoginButton();

        log.info("Step 03: Verify login error message displayed");
        verifyTrue(loginPage.isLoginErrorMessageDisplayed());
    }

    @Test(priority = 4)
    public void loginWithExistEmailAndBlankPassword() {
        log.info("Step 01: Refresh page and input registered email");
        loginPage.refreshCurrentPage(driver);
        loginPage.inputToEmail(getRegisteredEmail());

        log.info("Step 02: Click to Login button");
        loginPage.clickToLoginButton();

        log.info("Step 03: Verify login error message displayed");
        verifyTrue(loginPage.isLoginErrorMessageDisplayed());
    }

    @Test(priority = 5)
    public void loginWithExistEmailAndInvalidPassword() {
        log.info("Step 01: Refresh page and input registered email");
        loginPage.refreshCurrentPage(driver);
        loginPage.inputToEmail(getRegisteredEmail());

        log.info("Step 02: Input invalid password");
        loginPage.inputToPassword("1233");

        log.info("Step 03: Click to Login button");
        loginPage.clickToLoginButton();

        log.info("Step 04: Verify login error message displayed");
        verifyTrue(loginPage.isLoginErrorMessageDisplayed());
    }

    @Test(priority = 6)
    public void loginWithValidEmailAndPassword() {
        log.info("Step 01: Refresh page and input registered email");
        loginPage.refreshCurrentPage(driver);
        loginPage.inputToEmail(getRegisteredEmail());

        log.info("Step 02: Input valid password");
        loginPage.inputToPassword(SignUpFlowTest.PASSWORD);

        log.info("Step 03: Click to Login button");
        loginPage.clickToLoginButton();

        log.info("Step 04: Verify login successfully");
        dashBoardPage = PageGeneratorManager.getDashBoardPage(driver);
        verifyTrue(dashBoardPage.isLoginSuccessfully());
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }

    /**
     * Các case dùng email đã đăng ký cần SignUpFlowTest chạy trước trong cùng suite.
     */
    private String getRegisteredEmail() {
        String email = SignUpFlowTest.getRegisteredEmail();
        if (email == null) {
            throw new SkipException("No registered email: run SignUpFlowTest before LoginTest in the same suite");
        }
        return email;
    }
}
