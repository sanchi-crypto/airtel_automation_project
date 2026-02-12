package com.airtel.runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.airtel",
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber.json"
        },
        monochrome = true,
        publish = false
        // tags = "@smoke"   // Uncomment if you want to run specific tags
)

public class TestRunner extends AbstractTestNGCucumberTests {

    // This enables parallel execution support in TestNG
    @Override
    @DataProvider(parallel = false)   // change to true for parallel run
    public Object[][] scenarios() {
        return super.scenarios();
    }
}