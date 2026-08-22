package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

/**
 * Page Object for the Selenium Playground landing page.
 * Uses Link Text locator strategy.
 */
public class SeleniumPlaygroundPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators using Link Text strategy
    private By simpleFormDemoLink = By.linkText("Simple Form Demo");
    private By dragDropSlidersLink = By.linkText("Drag & Drop Sliders");
    private By inputFormSubmitLink = By.linkText("Input Form Submit");

    public SeleniumPlaygroundPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    public SimpleFormPage clickSimpleFormDemo() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(simpleFormDemoLink));
        link.click();
        return new SimpleFormPage(driver);
    }

    public DragDropSlidersPage clickDragDropSliders() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(dragDropSlidersLink));
        link.click();
        return new DragDropSlidersPage(driver);
    }

    public InputFormSubmitPage clickInputFormSubmit() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(inputFormSubmitLink));
        link.click();
        return new InputFormSubmitPage(driver);
    }
}
