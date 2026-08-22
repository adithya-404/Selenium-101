package tests;

import base.BaseTest;
import pages.DragDropSlidersPage;
import pages.SeleniumPlaygroundPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Scenario 2: Drag & Drop Sliders Verification.
 */
public class DragDropSlidersTest extends BaseTest {

    @Test(description = "Scenario 2: Validate slider movement to target value 95")
    public void testDragAndDropSlider() {
        SeleniumPlaygroundPage playgroundPage = new SeleniumPlaygroundPage(getDriver());

        // Step 1: Click "Drag & Drop Sliders"
        DragDropSlidersPage slidersPage = playgroundPage.clickDragDropSliders();

        // Step 2 & 3: Locate slider with default value 15 and move to 95
        slidersPage.moveSliderToValue(95);

        // Step 4: Validate/assert displayed range value is exactly 95
        String actualValue = slidersPage.getDisplayedSliderValue();
        Assert.assertEquals(actualValue, "95",
                "Slider validation failed! Expected slider range value to be '95' but was: " + actualValue);
    }
}
