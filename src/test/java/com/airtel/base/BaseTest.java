package com.airtel.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.airtel.utils.ConfigReader;

public class BaseTest {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver(ConfigReader.get("browser"));
        DriverFactory.getDriver().get(ConfigReader.get("url"));
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
