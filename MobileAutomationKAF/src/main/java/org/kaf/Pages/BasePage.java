package org.kaf.Pages;

import io.appium.java_client.AppiumDriver; // Correct AppiumDriver import
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

import java.time.Duration;

public class BasePage {
    // Correctly declare the driver as io.appium.java_client.AppiumDriver
    // The previous declaration 'protected org.kaf.utilities.AppiumDriver driver;'
    // implies you might have another class named AppiumDriver in your utilities package,
    // which is likely not what you intend here for the actual Appium driver instance.
    protected AppiumDriver driver;

    /**
     * Constructor to initialize the driver and PageFactory elements.
     * @param driver AppiumDriver instance.
     */
    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        // Initialize elements using AppiumFieldDecorator for mobile elements
        // The default implicit wait for elements located by AppiumFieldDecorator will be 0
        // unless you specify a timeout, which you are doing correctly here with Duration.ofSeconds(10).
//        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public BasePage() {
    }
}