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
import utilities.ExcelReader;

@Epic("Account")
@Feature("Register with data from Excel")
public class SignUpWithDataDrivenTest extends BaseTest {
    private static final String SHEET_NAME = "Sheet1";
    private static final int DATA_ROW_INDEX = 1;

    private final ExcelReader excelReader = new ExcelReader();
    private WebDriver driver;
    private HomePageObject homePage;
    private SignUpPageObject signUpPage;
    private String fullName;
    private String email;
    private String password;

    @Parameters({"browser", "server"})
    @BeforeClass
    public void beforeClass(String browserName, String serverName) {
        excelReader.switchToSheet(SHEET_NAME);
        fullName = excelReader.getCellData("FirstName", DATA_ROW_INDEX)
                + " " + excelReader.getCellData("LastName", DATA_ROW_INDEX);
        email = generateRandomEmail();
        password = excelReader.getCellData("Password", DATA_ROW_INDEX);

        driver = getBrowserEnvironment(browserName, serverName);
        homePage = PageGeneratorManager.getHomePage(driver);
        homePage.clickToCreateAccountButton();
        signUpPage = PageGeneratorManager.getSignUpPage(driver);
    }

    @Test
    public void signUpWithDataDriven() {
        log.info("Step 01: Input to Full Name: " + fullName);
        signUpPage.inputToFullName(fullName);

        log.info("Step 02: Input to Email: " + email);
        signUpPage.inputToEmail(email);

        log.info("Step 03: Input to Password and Confirm Password");
        signUpPage.inputToPassword(password);
        signUpPage.inputToConfirmPassword(password);

        log.info("Step 04: Click to Sign up button");
        signUpPage.clickToSignUpButton();

        log.info("Step 05: Verify register successfully message displayed");
        verifyTrue(signUpPage.isSignUpSuccessfullyMessageDisplayed());
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }
}
