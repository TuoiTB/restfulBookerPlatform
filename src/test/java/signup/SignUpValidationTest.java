package signup;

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
import pageobjects.SignUpPageObject;
import utilities.DataFaker;
import utilities.TestDataReader;

@Epic("Account")
@Feature("Register validation")
public class SignUpValidationTest extends BaseTest {
    private static final String INVALID_EMAIL = "Tuoi.mail";
    private static final String SHORT_PASSWORD = "1234";

    private final DataFaker dataFaker = new DataFaker();
    private WebDriver driver;
    private HomePageObject homePage;
    private SignUpPageObject signUpPage;
    private String fullName;
    private String validPassword;

    @Parameters({"browser", "server"})
    @BeforeClass
    public void beforeClass(String browserName, String serverName) {
        driver = getBrowserEnvironment(browserName, serverName);
        fullName = dataFaker.getFullName();
        validPassword = TestDataReader.getValue("signup.valid.password");
        homePage = PageGeneratorManager.getHomePage(driver);
    }

    @BeforeMethod
    public void openSignUpForm() {
        homePage.deleteCookies(driver);
        homePage.openUrl(driver, getBaseUrl());
        signUpPage = homePage.clickToCreateAccountButton();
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
        fillSignUpForm(fullName, INVALID_EMAIL, validPassword, validPassword);

        log.info("Step 05: Verify email error message displayed");
        verifyTrue(signUpPage.isEmailErrorMessageDisplayed());
    }

    @Test(priority = 3)
    public void registerWithAllValidRequiredData() {
        fillSignUpForm(fullName, generateRandomEmail("signup"), validPassword, validPassword);

        log.info("Step 05: Verify register successfully message displayed");
        verifyTrue(signUpPage.isSignUpSuccessfullyMessageDisplayed());
    }

    @Test(priority = 4)
    public void registerWithExistedEmail() {
        fillSignUpForm(fullName, TestDataReader.getValue("signup.existed.email"), validPassword, validPassword);

        log.info("Step 05: Verify email existed message displayed");
        verifyTrue(signUpPage.isEmailExistedMessageDisplayed());
    }

    @Test(priority = 5)
    public void registerWithPasswordLessThan6Characters() {
        fillSignUpForm(fullName, generateRandomEmail("signup"), SHORT_PASSWORD, SHORT_PASSWORD);

        log.info("Step 05: Verify password error message displayed");
        verifyTrue(signUpPage.isPasswordErrorMessageDisplayed());
    }

    @Test(priority = 6)
    public void registerWithPasswordAndConfirmPasswordNotMatch() {
        fillSignUpForm(fullName, generateRandomEmail("signup"), validPassword, SHORT_PASSWORD);

        log.info("Step 05: Verify confirm password error message displayed");
        verifyTrue(signUpPage.isConfirmPasswordErrorMessageDisplayed());
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }

    private void fillSignUpForm(String fullName, String email, String password, String confirmPassword) {
        log.info("Step 01: Input to Full Name: " + fullName);
        signUpPage.inputToFullName(fullName);

        log.info("Step 02: Input to Email: " + email);
        signUpPage.inputToEmail(email);

        log.info("Step 03: Input to Password and Confirm Password");
        signUpPage.inputToPassword(password);
        signUpPage.inputToConfirmPassword(confirmPassword);

        log.info("Step 04: Click to Sign up button");
        signUpPage.clickToSignUpButton();
    }
}
