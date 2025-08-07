package org.kaf.utilities;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File; // Required for File class
import java.io.IOException; // Required for handling IOException
import java.time.Duration;
import java.time.LocalDateTime; // Required for LocalDateTime
import java.time.format.DateTimeFormatter; // Required for DateTimeFormatter

// You'll need to add Apache Commons IO to your project dependencies (pom.xml or build.gradle)
import org.apache.commons.io.FileUtils; // Required for FileUtils.copyFile

public class TestUtils {

    /**
     * Takes a screenshot and saves it to the specified directory.
     *
     * @param driver         AppiumDriver instance.
     * @param screenshotName Name of the screenshot file (without extension).
     */
    public static void takeScreenshot(AppiumDriver driver, String screenshotName) {
        // Ensure the driver is an instance of TakesScreenshot
        if (!(driver instanceof TakesScreenshot)) {
            System.err.println("Driver does not support taking screenshots.");
            return;
        }

        File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        // Define the screenshots directory. It's good practice to ensure this directory exists.
        File screenshotDirectory = new File("screenshots");
        if (!screenshotDirectory.exists()) {
            screenshotDirectory.mkdirs(); // Creates the directory and any necessary but nonexistent parent directories.
        }

        String filePath = screenshotDirectory.getAbsolutePath() + File.separator + screenshotName + "_" + timestamp + ".png";

        try {
            FileUtils.copyFile(screenshotFile, new File(filePath));
            System.out.println("Screenshot saved: " + filePath);
        } catch (IOException e) {
            System.err.println("Failed to save screenshot: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Waits for an element to be visible.
     *
     * @param driver           AppiumDriver instance.
     * @param element          WebElement to wait for.
     * @param timeoutInSeconds Maximum time to wait in seconds.
     * @return The visible WebElement.
     */
    public static WebElement waitForVisibility(AppiumDriver driver, WebElement element, long timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Waits for an element to be clickable.
     *
     * @param driver           AppiumDriver instance.
     * @param element          WebElement to wait for.
     * @param timeoutInSeconds Maximum time to wait in seconds.
     * @return The clickable WebElement.
     */
    public static WebElement waitForClickability(AppiumDriver driver, WebElement element, long timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public static boolean isElementPresent(WebDriver driver, By by, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.presenceOfElementLocated(by));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
//    public static WebElement fluentWaitClickable(AppiumDriver driver, WebElement element, long timeoutInSeconds) {
//        // Default polling interval to 500 milliseconds (0.5 seconds)
//        return fluentWaitClickable(driver, element, timeoutInSeconds);
//    }

    // You might also have a simpler explicit wait version, like the one you had:

}
