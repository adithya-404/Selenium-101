package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

/**
 * Page Object for the Drag & Drop Sliders page.
 * Uses CSS Selector and ID locator strategies.
 */
public class DragDropSlidersPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators using CSS Selector and ID strategies
    private By slider3Input = By.cssSelector("#slider3 input[type='range']");
    private By slider3Output = By.id("rangeSuccess");

    public DragDropSlidersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    /**
     * Retrieves the displayed slider output value.
     */
    public String getDisplayedSliderValue() {
        WebElement outputElement = wait.until(ExpectedConditions.visibilityOfElementLocated(slider3Output));
        return outputElement.getText().trim();
    }

    /**
     * Moves the default value 15 slider until its displayed value equals targetValue.
     * Uses Selenium Actions API and keyboard arrow interaction to manipulate the UI slider directly.
     */
    public DragDropSlidersPage moveSliderToValue(int targetValue) {
        WebElement slider = wait.until(ExpectedConditions.visibilityOfElementLocated(slider3Input));

        // Click slider element to focus
        slider.click();

        int currentValue = Integer.parseInt(getDisplayedSliderValue());

        // First attempt a coarse drag with Actions API if there's a large delta
        if (Math.abs(targetValue - currentValue) > 5) {
            int sliderWidth = slider.getSize().getWidth();
            int min = Integer.parseInt(slider.getAttribute("min") != null ? slider.getAttribute("min") : "1");
            int max = Integer.parseInt(slider.getAttribute("max") != null ? slider.getAttribute("max") : "100");
            double pixelsPerUnit = (double) sliderWidth / (max - min);

            int offset = (int) Math.round((targetValue - currentValue) * pixelsPerUnit);
            Actions action = new Actions(driver);
            action.clickAndHold(slider).moveByOffset(offset, 0).release().perform();
            currentValue = Integer.parseInt(getDisplayedSliderValue());
        }

        // Fine-tune using keyboard arrow keys to guarantee exact targetValue
        int maxAttempts = 120;
        int attempts = 0;

        while (currentValue != targetValue && attempts < maxAttempts) {
            if (currentValue < targetValue) {
                slider.sendKeys(Keys.ARROW_RIGHT);
            } else {
                slider.sendKeys(Keys.ARROW_LEFT);
            }
            currentValue = Integer.parseInt(getDisplayedSliderValue());
            attempts++;
        }

        System.out.println("Slider position adjusted. Final displayed value: " + getDisplayedSliderValue());
        return this;
    }
}
