package com.kaf.runner; // Keep this package for the runner itself

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features", // Path to your feature files
        glue = "org.kaf", // This should be the base package for all your step definitions and hooks
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber-html-report.html",
                "json:target/cucumber-reports/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" // Extent Report Adapter
        },
        monochrome = true,
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        dryRun = false, // Fixed: Added a comma here
        tags = "@MP19-T738" // Fixed: No comma needed after the last option
)
public class TestRunner {
    // This class will be empty, Cucumber will use the annotations
}