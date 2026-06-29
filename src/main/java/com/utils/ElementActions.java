package com.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementActions {
    private final WebDriverWait wait;
    private final WebDriver driver;

    public ElementActions(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public WebElement find(By locator) {
        return driver.findElement(locator);
    }

    public void set(By locator, String text) {
        WebElement webElement = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        webElement.clear();
        webElement.sendKeys(text);
    }

    public void setAndEnter(By locator, String text) {
        WebElement webElement = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        webElement.clear();
        webElement.sendKeys(text + Keys.ENTER);
    }

    public void setAndTab(By locator, String text) {
        WebElement webElement = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        webElement.clear();
        webElement.sendKeys(text + Keys.TAB);
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public String getText(By locator) {
        try {

            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
        } catch (TimeoutException e) {
            return "";
        }
    }

    public String getElementAttributeText(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getAttribute("value");
        } catch (TimeoutException e) {
            return "";
        }
    }

    public boolean waitForUrlToContain(String fraction) {
        try {
            return wait.until(ExpectedConditions.urlContains(fraction));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isElementVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getTextAfterPresence(By locator) {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator)).getText();
        } catch (TimeoutException e) {
            return "";
        }
    }

    public boolean verifyAttributeToBe(By locator, String attribute, String expectedValue) {
        try {
            return wait.until(ExpectedConditions.attributeToBe(locator, attribute, expectedValue));
        } catch (WebDriverException e) {
            System.out.println("⚠️ 屬性驗證未通過或超時。元素: " + locator + ", 屬性: " + attribute + ", 預期值: " + expectedValue);
            return false;
        }
    }
}
