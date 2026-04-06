package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.TimeoutException;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FormPage;
import utils.DriverSetup;

@Epic("Automation Test")
@Feature("Form Fields")
public class FormTest {

    private static final Logger logger = LogManager.getLogger(FormTest.class);
    private FormPage formPage;

    @BeforeMethod
    public void setUp() {
        DriverSetup.setupDriver();
        logger.info("Navigating to the form page...");
        DriverSetup.getDriver().get("https://practice-automation.com/form-fields/"); // убраны пробелы
        formPage = new FormPage();
    }

    @Test
    @Description("TC-001: Positive test — fill all fields and submit form successfully")
    public void testFormSubmission() {
        logger.info("Starting positive form submission test...");
        formPage
                .enterName("Test User")
                .enterPassword("SecurePass123!")
                .selectDrinks("Milk", "Coffee")
                .selectColor("Yellow")
                .selectLikeAutomation("yes")
                .enterEmail("test@example.com")
                .fillMessage();

        formPage.clickSubmit();

        String alertText = formPage.getAlertText();
        Assert.assertEquals(alertText, "Message received!", "Alert text mismatch!");
        logger.info("Positive test passed.");
    }

    @Test
    @Description("TC-002: Negative test — submit form without name (required field)")
    public void testFormSubmissionWithoutName() {
        logger.info("Starting negative test: empty name field");
        formPage
                .enterPassword("SecurePass123!")
                .selectDrinks("Milk", "Coffee")
                .selectColor("Yellow")
                .selectLikeAutomation("undecided")
                .enterEmail("test@example.com")
                .fillMessage();

        formPage.clickSubmit();

        try {
            String alertText = formPage.getAlertText();
            Assert.fail("Form was submitted without name! Alert appeared: " + alertText);
        } catch (TimeoutException e) {
            logger.info("No alert appeared — form submission correctly blocked.");
        }
    }

    @AfterMethod
    public void tearDown() {
        DriverSetup.quitDriver();
    }
}