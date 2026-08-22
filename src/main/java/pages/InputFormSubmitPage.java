package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

/**
 * Page Object for the Input Form Submit page.
 * Uses ID, Name, XPath, and CSS Selector locator strategies.
 */
public class InputFormSubmitPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Form field locators
    private By nameInput = By.id("name");
    private By emailInput = By.id("inputEmail4");
    private By passwordInput = By.id("inputPassword4");
    private By companyInput = By.id("company");
    private By websiteInput = By.id("websitename");

    private By countryDropdown = By.name("country");

    private By cityInput = By.id("inputCity");
    private By address1Input = By.id("inputAddress1");
    private By address2Input = By.id("inputAddress2");
    private By stateInput = By.id("inputState");
    private By zipInput = By.id("inputZip");

    // Submit button
    private By submitButton = By.xpath("//button[text()='Submit']");

    // Success message
    private By successMessage = By.cssSelector("p.success-msg");

    /**
     * Constructor
     */
    public InputFormSubmitPage(WebDriver driver) {
        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(ConfigReader.getExplicitWait())
        );
    }

    /**
     * Click Submit button.
     *
     * First attempts a normal Selenium click.
     * If Safari/Grid throws a WebDriverException,
     * JavaScript click is used as a fallback.
     */
    public InputFormSubmitPage clickSubmit() {

        WebElement btn = wait.until(
                ExpectedConditions.presenceOfElementLocated(submitButton)
        );

        try {

            // Scroll button into view
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    btn
            );

            // Try normal Selenium click
            wait.until(
                    ExpectedConditions.elementToBeClickable(submitButton)
            ).click();

            System.out.println(
                    "[INFO] Submit clicked using normal Selenium click."
            );

        } catch (WebDriverException e) {

            System.out.println(
                    "[INFO] Normal Selenium click failed. "
                    + "Using JavaScript click fallback."
            );

            System.out.println(
                    "[DEBUG] Click error: " + e.getMessage()
            );

            // Find the button again
            btn = wait.until(
                    ExpectedConditions.presenceOfElementLocated(submitButton)
            );

            // JavaScript click fallback
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();",
                    btn
            );

            System.out.println(
                    "[INFO] Submit clicked using JavaScript fallback."
            );
        }

        return this;
    }

    /**
     * Gets the HTML5 browser validation message
     * from the Name input field.
     */
    public String getNameValidationMessage() {

        WebElement nameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(nameInput)
        );

        return nameField.getAttribute("validationMessage");
    }

    /**
     * Fill Name.
     */
    public InputFormSubmitPage fillName(String name) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(nameInput)
        );

        field.clear();
        field.sendKeys(name);

        return this;
    }

    /**
     * Fill Email.
     */
    public InputFormSubmitPage fillEmail(String email) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailInput)
        );

        field.clear();
        field.sendKeys(email);

        return this;
    }

    /**
     * Fill Password.
     */
    public InputFormSubmitPage fillPassword(String password) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordInput)
        );

        field.clear();
        field.sendKeys(password);

        return this;
    }

    /**
     * Fill Company.
     */
    public InputFormSubmitPage fillCompany(String company) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(companyInput)
        );

        field.clear();
        field.sendKeys(company);

        return this;
    }

    /**
     * Fill Website.
     */
    public InputFormSubmitPage fillWebsite(String website) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(websiteInput)
        );

        field.clear();
        field.sendKeys(website);

        return this;
    }

    /**
     * Select Country from dropdown.
     */
    public InputFormSubmitPage selectCountry(String visibleText) {

        WebElement selectElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(countryDropdown)
        );

        Select select = new Select(selectElement);

        select.selectByVisibleText(visibleText);

        return this;
    }

    /**
     * Fill City.
     */
    public InputFormSubmitPage fillCity(String city) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(cityInput)
        );

        field.clear();
        field.sendKeys(city);

        return this;
    }

    /**
     * Fill Address 1.
     */
    public InputFormSubmitPage fillAddress1(String address1) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(address1Input)
        );

        field.clear();
        field.sendKeys(address1);

        return this;
    }

    /**
     * Fill Address 2.
     */
    public InputFormSubmitPage fillAddress2(String address2) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(address2Input)
        );

        field.clear();
        field.sendKeys(address2);

        return this;
    }

    /**
     * Fill State.
     */
    public InputFormSubmitPage fillState(String state) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(stateInput)
        );

        field.clear();
        field.sendKeys(state);

        return this;
    }

    /**
     * Fill ZIP code.
     */
    public InputFormSubmitPage fillZip(String zip) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(zipInput)
        );

        field.clear();
        field.sendKeys(zip);

        return this;
    }

    /**
     * Get success message after successful form submission.
     */
    public String getSuccessMessage() {

        WebElement messageElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage)
        );

        return messageElement.getText().trim();
    }
}