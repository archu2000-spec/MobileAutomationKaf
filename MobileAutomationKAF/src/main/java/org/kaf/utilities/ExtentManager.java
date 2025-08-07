// --- ExtentManager.java ---
// This class manages the setup and teardown of the Extent Report.

package org.kaf.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    // This method sets up the report. You only need to call this once.
    public synchronized static ExtentReports getExtentReports() {
        if (extent == null) {
            String reportFileName = System.getProperty("user.dir") + "/target/ExtentReport.html";
            ExtentSparkReporter htmlReporter = new ExtentSparkReporter(reportFileName);
            htmlReporter.config().setTheme(Theme.STANDARD);
            htmlReporter.config().setDocumentTitle("KAF Bank Automation Report");
            htmlReporter.config().setReportName("KAF DB Bank Functional Test Report");

            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
            extent.setSystemInfo("Tester Name", "Your Name");
        }
        return extent;
    }

    // This method creates a new test entry in the report for a new scenario.
    public synchronized static ExtentTest startTest(String testName, String description) {
        ExtentTest extentTest = getExtentReports().createTest(testName, description);
        test.set(extentTest);
        return extentTest;
    }

    // This method returns the current test instance for logging steps.
    public synchronized static ExtentTest getTest() {
        return test.get();
    }
}
