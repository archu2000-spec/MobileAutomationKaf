package org.kaf.utilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.Platform; // Still imported, but not used in the current version of the code
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration; // Added for implicit wait

public class AppiumDriverSetup {
    public static AndroidDriver driver; // Make it static if accessed by static getDriver()

    // It's good practice to declare methods that can throw checked exceptions
    // like MalformedURLException
    public void initializeDriver(String scenarioName) throws MalformedURLException {
        System.out.println("Scenario: '" + scenarioName + "' - Setting up Appium driver...");
        try {
            UiAutomator2Options options = new UiAutomator2Options();

            // Using UiAutomator2Options specific setters for clarity and type safety
            options.setPlatformName("Android");
            options.setDeviceName("vivo V23e 5G");
            options.setAppPackage("com.kdb.kafdigitalbanking");
            options.setAppActivity("com.kdb.kafdigitalbanking.OnlineBanking");
            options.setAutomationName("uiAutomator2");
            options.setCapability("noReset", true);
            options.setCapability("fullReset", false);


            // IMPORTANT: If your app is not guaranteed to be installed, or if you want
            // Appium to handle the installation, uncomment and provide the actual path to your APK.
            // caps.setApp("C:/path/to/your/app.apk"); // Example: "C:/Users/archanamunusamy/Downloads/your_app.apk"

            URL appiumServerURL = new URL("http://127.0.0.1:4723"); // Appium server URL (no /wd/hub suffix needed for newer Appium versions)

            driver = new AndroidDriver(appiumServerURL, options);

            // Set implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            System.out.println("AppiumDriverSetup: Appium Driver initialized successfully. Session ID: " +
                    (driver.getSessionId() != null ? driver.getSessionId().toString() : "N/A"));

        } catch (MalformedURLException e) {
            System.err.println("AppiumDriverSetup: Malformed URL for Appium server - " + e.getMessage());
            e.printStackTrace();
            throw e; // Re-throw the specific exception
        } catch (Exception e) {
            System.err.println("An unexpected error occurred during Appium driver setup in AppiumDriverSetup.initializeDriver(): " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize Appium Driver in AppiumDriverSetup. Check Appium server and capabilities. Original error: " + e.getMessage(), e);
        }
    }

    public static AndroidDriver getDriver() {
        if (driver == null) {
            System.err.println("AppiumDriverSetup: getDriver() called, but driver is null. Initialization likely failed.");
            throw new IllegalStateException("Appium Driver in AppiumDriverSetup is null. Call initializeDriver first and ensure it succeeded.");
        }
        return driver;
    }

    // This method should be properly closed if uncommented
//    public void quitDriver() {
//        if (driver != null) {
//            System.out.println("AppiumDriverSetup: Quitting Appium driver (Session ID: " + driver.getSessionId() + ")");
//            try {
//                driver.quit();
//                System.out.println("AppiumDriverSetup: Appium driver quit successfully.");
//            } catch (Exception e) {
//                System.err.println("AppiumDriverSetup: Error during driver.quit() - " + e.getMessage());
//                e.printStackTrace();
//            } finally {
//                driver = null; // Important to release the driver instance
//            }
//        } else {
//            System.out.println("AppiumDriverSetup: quitDriver() called, but driver was already null.");
//        }
//    }
}