package com.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptUtility {
    private final WebDriver driver;

    public JavaScriptUtility (WebDriver driver) {
        this.driver = driver;
    }

    public void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
    }

    public void clearShoppingCart() {
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear()");

    }
}
