package contact;

import commons.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageobjects.HomePageObject;
import pageobjects.PageGeneratorManager;
import pageobjects.components.ContactFormComponent;
import utilities.ExcelReader;

/**
 * Mỗi dòng của sheet ContactValidation (testData.xlsx) là một case nhập sai và câu báo lỗi mong đợi.
 */
@Epic("Front page")
@Feature("Contact form validation from Excel")
public class ContactFormDataDrivenTest extends BaseTest {
    private static final String SHEET_NAME = "ContactValidation";

    private WebDriver driver;
    private HomePageObject homePage;
    private ContactFormComponent contactForm;

    @Parameters({"browser", "server"})
    @BeforeClass
    public void beforeClass(String browserName, String serverName) {
        driver = getBrowserEnvironment(browserName, serverName);
    }

    @BeforeMethod
    public void openHomePage() {
        deleteAllCookies();
        openUrl(getBaseUrl());
        homePage = PageGeneratorManager.getHomePage(driver);
        contactForm = homePage.getContactForm();
    }

    @DataProvider(name = "contactValidationData")
    public Object[][] provideContactValidationData() {
        ExcelReader excelReader = new ExcelReader();
        excelReader.switchToSheet(SHEET_NAME);
        int rowCount = excelReader.getDataRowCount();
        Object[][] data = new Object[rowCount][];
        for (int row = 1; row <= rowCount; row++) {
            data[row - 1] = new Object[]{
                    excelReader.getCellData("CaseName", row),
                    excelReader.getCellData("Name", row),
                    excelReader.getCellData("Email", row),
                    excelReader.getCellData("Phone", row),
                    excelReader.getCellData("Subject", row),
                    excelReader.getCellData("Message", row),
                    excelReader.getCellData("ExpectedError", row)
            };
        }
        return data;
    }

    @Test(dataProvider = "contactValidationData")
    public void submitWithInvalidData(String caseName, String name, String email, String phone, String subject,
                                      String message, String expectedError) {
        log.info("Step 01: [" + caseName + "] Input contact form: name=" + name + ", email=" + email
                + ", phone=" + phone + ", subject=" + subject);
        contactForm.inputToAllFields(name, email, phone, subject, message);

        log.info("Step 02: [" + caseName + "] Click to Submit button");
        contactForm.clickToSubmitButton();

        log.info("Step 03: [" + caseName + "] Verify error message '" + expectedError + "' displayed");
        verifyTrue(contactForm.isErrorMessageDisplayed(expectedError));
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        quitBrowserDriver();
    }
}
