package com.base;

import com.pages.HomePage;
import com.utils.ConfigReader;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BaseTest {
    protected WebDriver driver;
    protected HomePage homePage;

    @BeforeMethod
    public void setup() {
        String browserType = ConfigReader.getProperty("browser");

        driver = switch (browserType) {
            case "chrome"  -> new ChromeDriver();
            case "firefox" -> new FirefoxDriver();
            case "edge"    -> new EdgeDriver();
            default -> throw new IllegalArgumentException("❌ 不支援的瀏覽器類型: " + browserType);
        };

        driver.manage().window().maximize();

        // 2. 根據目前設定的環境 (env)，動態動態決定拿哪一個網址
        String currentEnv = ConfigReader.getProperty("env"); // 得到 "qa"
        String targetUrl = ConfigReader.getProperty(currentEnv + ".url"); // 組裝成 "qa.url" 並取得網址

        driver.get(targetUrl);
        homePage = new HomePage(driver);
    }

    @AfterMethod
    public void takeFailedResultScreenShot(ITestResult testResult) {
        if (ITestResult.FAILURE == testResult.getStatus()) {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

            // 取得失敗的測試案例名稱
            String testName = testResult.getName();

            // 取得專案根目錄路徑，並指定存放在 target/screenshots 資料夾下
            // 檔名組裝成：testName_timestamp.png
            String projectRoot = System.getProperty("user.dir");
            String screenshotPath = projectRoot + File.separator + "target"
                    + File.separator + "screenshots"
                    + File.separator + testName + "_" + timestamp + ".png";

            try {
                TakesScreenshot screenshot = (TakesScreenshot) driver;
                File source = screenshot.getScreenshotAs(OutputType.FILE);
                File destination = new File(screenshotPath);

                // if file path does not exist, create dir
                if (destination.getParentFile() != null) {
                    Files.createDirectories(Paths.get(destination.getParentFile().getAbsolutePath()));
                }

                FileHandler.copy(source, destination);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
