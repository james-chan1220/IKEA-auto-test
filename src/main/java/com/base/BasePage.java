package com.base;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.ConfigReader;
import com.utils.ElementActions;

/// Common method that will be shared among pages
public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected ElementActions element;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        // explicit wait 10s
        int TIMEOUT_EXPLICIT = Integer.parseInt(ConfigReader.getProperty("timeout.explicit"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_EXPLICIT));
        this.element = new ElementActions(driver, this.wait);
    }
}
