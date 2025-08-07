package org.kaf.Hooks;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.kaf.utilities.AppiumDriverSetup;
import org.kaf.utilities.ExtentManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.util.Base64;

public class AppiumHooks {

    private AppiumDriverSetup appiumDriverSetup;

    @Before(order = 0)
    public void setupDriver(Scenario scenario) {
        System.out.println("AppiumHooks: Initializing Appium Driver...");
        appiumDriverSetup = new AppiumDriverSetup();
        try {
            // Pass the scenario name as the required String argument
            appiumDriverSetup.initializeDriver(scenario.getName());
        } catch (Exception e) {
            System.err.println("AppiumHooks: Error during Appium driver setup - " + e.getMessage());
            throw new RuntimeException("Failed to initialize Appium driver.", e);
        }
    }

    public static AppiumDriver getDriver() {
        AppiumDriver driver = AppiumDriverSetup.getDriver(); // Get driver from your setup class
        return driver;
    }


    @Before(order = 1)
    public void beforeScenario(Scenario scenario) {
        System.out.println("AppiumHooks: @Before hook for scenario: " + scenario.getName());
        ExtentManager.startTest(scenario.getName(), "Scenario Description");
    }

    @AfterStep
    public void addScreenshot(Scenario scenario) {
        AppiumDriver driver = AppiumDriverSetup.getDriver();
        if (driver != null) {
            try {
                byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                String base64Screenshot = Base64.getEncoder().encodeToString(screenshotBytes);
                // Attach the screenshot to the Cucumber report
                scenario.attach(screenshotBytes, "image/png", "Screenshot at Step");

                // Attach to Extent Report for both pass and fail steps
                if (scenario.isFailed()) {
                    ExtentManager.getTest().fail("Step Failed:", MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
                } else {
                    ExtentManager.getTest().pass("Step Passed:", MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
                }
            } catch (Exception e) {
                System.err.println("Error capturing screenshot: " + e.getMessage());
            }
        }
    }

    @After(order = 1)
    public void afterScenario(Scenario scenario) {
        System.out.println("AppiumHooks: @After hook for scenario: " + scenario.getName() + " - Status: " + scenario.getStatus());

        if (scenario.isFailed()) {
            ExtentManager.getTest().fail("Scenario Failed");
        } else if (scenario.getStatus() == io.cucumber.java.Status.PASSED) {
            ExtentManager.getTest().pass("Scenario Passed");
        } else {
            ExtentManager.getTest().skip("Scenario was skipped");
        }

        ExtentManager.getExtentReports().flush();
    }

//    @After(order = 0)
//    public void tearDown() {
//        System.out.println("AppiumHooks: Tearing down driver...");
//        if (appiumDriverSetup != null) {
//            appiumDriverSetup.quitDriver();
//        }
    }

