package org.kaf.utilities;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;

public class MobileScrollUtils {

    /**
     * Scrolls down on the screen until the specified element is found.
     * Throws an exception if the element is not found after a certain number of scrolls.
     *
     * @param driver    The AppiumDriver instance.
     * @param locator   The By locator of the element to scroll to.
     * @param maxScrolls The maximum number of scrolls to attempt.
     */
    public static void scrollDownToElement(AppiumDriver driver, By locator, int maxScrolls) {
        // Get the size of the device screen to determine scroll coordinates
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8); // Start the swipe from 80% of the screen height
        int endY = (int) (size.height * 0.2);   // End the swipe at 20% of the screen height

        // Create a PointerInput for a finger touch action
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        // Loop to perform scrolls
        for (int i = 0; i < maxScrolls; i++) {
            try {
                // Check if the element is displayed before and after each scroll
                WebElement element = new WebDriverWait(driver, Duration.ofSeconds(1))
                        .until(ExpectedConditions.presenceOfElementLocated(locator));

                if (element.isDisplayed()) {
                    System.out.println("Element found after " + (i + 10) + " scroll attempts.");
                    return; // Element is found, exit the method
                }
            } catch (Exception ignored) {
                // Element not found on the screen, perform a scroll gesture
                System.out.println("Element not found. Performing scroll " + (i + 10) + " of " + maxScrolls);

                Sequence scrollSequence = new Sequence(finger, 1)
                        .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                        .addAction(finger.createPointerDown(0)) // Corrected: Using integer 0 for left button
                        .addAction(new Pause(finger, Duration.ofMillis(500)))
                        .addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), startX, endY))
                        .addAction(finger.createPointerUp(0)); // Corrected: Using integer 0 for left button

                driver.perform(Collections.singletonList(scrollSequence));
            }
        }
        // If the element is still not found after all scrolls, throw an exception
        throw new RuntimeException("Element with locator " + locator.toString() + " was not found after " + maxScrolls + " scrolls.");
    }
}
