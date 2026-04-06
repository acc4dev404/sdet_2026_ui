package pages;

import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverSetup;

import java.time.Duration;
import java.util.List;

public class FormPage {

    private static final Logger logger = LogManager.getLogger(FormPage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(id = "name-input")
    private WebElement nameField;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "message")
    private WebElement messageField;

    @FindBy(id = "submit-btn")
    private WebElement submitButton;

    @FindBy(id = "automation")
    private WebElement likeAutomationSelect;

    @FindBy(css = "input[type='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//input[@name='fav_color']")
    private List<WebElement> favColorRadioButtons;

    @FindBy(xpath = "//input[@name='fav_drink']")
    private List<WebElement> favDrinkCheckboxes;

    @FindBy(xpath = "//label[contains(text(),'Automation tools')]/following-sibling::ul/li")
    private List<WebElement> automationToolsList;

    public FormPage() {
        this.driver = DriverSetup.getDriver();
        this.wait = DriverSetup.getWait();
        PageFactory.initElements(driver, this);
    }

    @Step("Enter name: {name}")
    public FormPage enterName(String name) {
        WebElement element = wait.until(ExpectedConditions.visibilityOf(nameField));
        element.clear();
        element.sendKeys(name);
        logger.info("Entered name: {}", name);
        return this;
    }

    @Step("Enter password: {password}")
    public FormPage enterPassword(String password) {
        WebElement element = wait.until(ExpectedConditions.visibilityOf(passwordField));
        element.clear();
        element.sendKeys(password);
        logger.info("Entered password: {}", password);
        return this;
    }

    @Step("Enter email: {email}")
    public FormPage enterEmail(String email) {
        WebElement element = wait.until(ExpectedConditions.visibilityOf(emailField));
        element.clear();
        element.sendKeys(email);
        logger.info("Entered email: {}", email);
        return this;
    }

    @Step("Fill message with automation tools count and longest tool name")
    public FormPage fillMessage() {
        wait.until(ExpectedConditions.visibilityOfAllElements(automationToolsList));
        int toolsCount = automationToolsList.size();
        String longestTool = automationToolsList.stream()
                .map(WebElement::getText)
                .reduce("", (a, b) -> b.length() > a.length() ? b : a)
                .trim();

        String message = toolsCount + " " + longestTool;
        WebElement msgField = wait.until(ExpectedConditions.visibilityOf(messageField));
        msgField.clear();
        msgField.sendKeys(message);
        logger.info("Filled message: '{}'", message);
        return this;
    }

    @Step("Select drinks: {drinks}")
    public FormPage selectDrinks(String... drinks) {
        wait.until(ExpectedConditions.visibilityOfAllElements(favDrinkCheckboxes));
        for (String drink : drinks) {
            for (WebElement checkbox : favDrinkCheckboxes) {
                if (drink.equals(checkbox.getAttribute("value"))) {
                    if (!checkbox.isSelected()) {
                        checkbox.click();
                    }
                    break;
                }
            }
        }
        logger.info("Selected drinks: {}", String.join(", ", drinks));
        return this;
    }

    @Step("Select favorite color: {color}")
    public FormPage selectColor(String color) {
        wait.until(ExpectedConditions.visibilityOfAllElements(favColorRadioButtons));
        for (WebElement radio : favColorRadioButtons) {
            if (color.equals(radio.getAttribute("value"))) {
                if (!radio.isSelected()) {
                    radio.click();
                }
                break;
            }
        }
        logger.info("Selected color: {}", color);
        return this;
    }

    @Step("Select automation preference: {option}")
    public FormPage selectLikeAutomation(String option) {
        WebElement selectElement = wait.until(ExpectedConditions.visibilityOf(likeAutomationSelect));
        Select select = new Select(selectElement);
        select.selectByValue(option);
        logger.info("Selected automation option: {}", option);
        return this;
    }

    @Step("Click Submit button")
    public void clickSubmit() {
        wait.until(ExpectedConditions.visibilityOf(submitButton));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", submitButton);
        wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        try {
            submitButton.click();
        } catch (ElementClickInterceptedException e) {
            logger.warn("Regular click failed, trying JavaScript click...");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);
        }
        logger.info("Submit button clicked successfully.");
    }

    @Step("Get alert text")
    public String getAlertText() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        logger.info("Alert text: {}", text);
        return text;
    }

    @Attachment(value = "Screenshot on failure", type = "image/png")
    public byte[] takeScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}