package signup;

import commons.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageobjects.HomePageObject;
import pageobjects.PageGeneratorManager;
import pageobjects.SignUpPageObject;
import utilities.DataFaker;

@Epic("Account")
@Feature("Register validation")
public class SignUpValidationTest extends BaseTest {
    private static final String EXISTED_EMAIL = "Tuoitb@mail.com";

    private final DataFaker dataFaker = new DataFaker();
    private WebDriver driver;
    private HomePageObject homePage;
    private SignUpPageObject signUpPage;
    private String fullName;
    private String email;

    @Parameters({"browser", "server"})
    @BeforeClass
    public void beforeClass(String browserName, String serverName) {
        driver = getBrowserEnvironment(browserName, serverName);
        fullName = dataFaker.getFullName();
        email = generateRandomEmail();
        homePage = PageGeneratorManager.getHomePage(driver);
        homePage.clickToCreateAccountButton();
        signUpPage = PageGeneratorManager.getSignUpPage(driver);
    }

    @Test(priority = 1)
    public void registerWithEmptyData() {
        log.info("Step 01: Click to Sign up button");
        signUpPage.clickToSignUpButton();

        log.info("Step 02: Verify required messages displayed");
        verifyTrue(signUpPage.isRequiredMessageDisplayedByFieldName("First name"));
        verifyTrue(signUpPage.isRequiredMessageDisplayedByFieldName("Last name"));
        verifyTrue(signUpPage.isRequiredMessageDisplayedByFieldName("Email"));
        verifyTrue(signUpPage.isRequiredMessageDisplayedByFieldName("Password"));
    }

    @Test(priority = 2)
    public void registerWithInvalidEmail() {
        fillSignUpForm(fullName, "Tuoi.mail", SignUpFlowTest.PASSWORD, SignUpFlowTest.PASSWORD);

        log.info("Step 06: Verify email error message displayed");
        verifyTrue(signUpPage.isEmailErrorMessageDisplayed());
    }

    @Test(priority = 3)
    public void registerWithAllValidRequiredData() {
        fillSignUpForm(fullName, email, SignUpFlowTest.PASSWORD, SignUpFlowTest.PASSWORD);

        log.info("Step 06: Verify register successfully message displayed");
        verifyTrue(signUpPage.isSignUpSuccessfullyMessageDisplayed());
    }

    @Test(priority = 4)
    public void registerWithExistedEmail() {
        fillSignUpForm(fullName, EXISTED_EMAIL, SignUpFlowTest.PASSWORD, SignUpFlowTest.PASSWORD);

        log.info("Step 06: Verify email existed message displayed");
        verifyTrue(signUpPage.isEmailExistedMessageDisplayed());
    }

    @Test(priority = 5)
    public void registerWithPasswordLessThan6Characters() {
        fillSignUpForm(fullName, email, "1234", "1234");

        log.info("Step 06: Verify password error message displayed");
        verifyTrue(signUpPage.isPasswordErrorMessageDisplayed());
    }

    @Test(priority = 6)
    public void registerWithPasswordAndConfirmPasswordNotMatch() {
        fillSignUpForm(fullName, email, SignUpFlowTest.PASSWORD, "1234");

        log.info("Step 06: Verify confirm password error message displayed");
        verifyTrue(signUpPage.isConfirmPasswordErrorMessageDisplayed());
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }

    private void fillSignUpForm(String fullName, String email, String password, String confirmPassword) {
        log.info("Step 01: Open Sign up form");
        signUpPage.clickToSignUpLink();

        log.info("Step 02: Input to Full Name: " + fullName);
        signUpPage.inputToFullName(fullName);

        log.info("Step 03: Input to Email: " + email);
        signUpPage.inputToEmail(email);

        log.info("Step 04: Input to Password and Confirm Password");
        signUpPage.inputToPassword(password);
        signUpPage.inputToConfirmPassword(confirmPassword);

        log.info("Step 05: Click to Sign up button");
        signUpPage.clickToSignUpButton();
    }
}
