package com.airtel.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    By loginBtn = By.xpath("//a[contains(text(),'Login')]");
    By mobileInput = By.id("mobileNumber");
    By continueBtn = By.xpath("//button[contains(text(),'Continue')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public void loginWithMobile(String mobile) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(mobileInput))
            .sendKeys(mobile);
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }
}