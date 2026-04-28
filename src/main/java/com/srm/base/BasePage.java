package com.srm.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.*;

import com.srm.utils.ConfigReader;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;

        int timeout = new ConfigReader().getTimeout();
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    // ✅ Wait for single element visible
    public void waitForElement(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    // ✅ Wait for list of elements
    public void waitForAllElements(List<WebElement> elements) {
        wait.until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    // 🔥 VERY IMPORTANT (you are missing this)
    public void waitForClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    // 🔥 More stable (locator-based wait)
    public void waitForElement(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // ✅ Safe click (prevents failures)
    public void click(WebElement element) {
        waitForClickable(element);
        element.click();
    }

    // ✅ Safe sendKeys
    public void type(WebElement element, String text) {
        waitForElement(element);
        element.clear();
        element.sendKeys(text);
    }
}