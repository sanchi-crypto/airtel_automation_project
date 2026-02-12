package com.airtel.stepdefinitions;
import com.airtel.base.BaseTest;
import com.airtel.base.DriverFactory;
import com.airtel.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps extends BaseTest {

    LoginPage loginPage;

    @Given("user opens Airtel website")
    public void open_site() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.clickLogin();
    }

    @When("user logs in using mobile number {string}")
    public void login(String mobile) {
        loginPage.loginWithMobile(mobile);
    }

    @Then("OTP screen should be shown")
    public void otp_screen() {
        // Validate OTP screen text / heading
    	System.out.println("Hello");
    }
}