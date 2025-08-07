package com.example.runners; // Keep this package for the runner itself

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features", // Path to your feature files
        glue = "org.kaf.StepDefinitions",         // UPDATED: Path to your step definitions
        plugin = {
                "pretty",
                "json:target/json-reports/cucumber.json", // Generate JSON report
                "html:target/cucumber-reports/cucumber-html-report.html" // Generate basic HTML report
        },
        monochrome = true,
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        dryRun = false // Set to true to check if all steps have definitions
)
public class TestRunner {
    // This class will be empty, Cucumber will use the annotations
}
