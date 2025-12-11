package org.example.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.nio.file.Files;

public class BaseTest {
    protected WebDriver driver;
    private ChromeOptions options;

    @BeforeMethod
    public void setup() throws Exception {
        options = new ChromeOptions();

        // נתיב ל-Chrome Portable שלך
//        options.setBinary("C:\\chrome141\\GoogleChromePortable64\\App\\Chrome-bin\\chrome.exe");
        // יצירת תיקייה זמנית ייחודית לפרופיל משתמש
//        File tempProfile = Files.createTempDirectory("chrome-user-data").toFile();
//        options.addArguments("--user-data-dir=" + tempProfile.getAbsolutePath());


        options.addArguments("--user-data-dir=C:\\Users\\neomi\\AppData\\Local\\Google\\Chrome\\AutomationProfile");
//        options.addArguments("--profile-directory=AutomationProfile");
        options.addArguments("--no-first-run"); // מונע wizard של הרצה ראשונה
        options.addArguments("--no-default-browser-check"); // מונע בדיקה של הדפדפן כברירת מחדל
        options.addArguments("--disable-extensions"); // מבטל הרחבות שעשויות ליצור בעיות
        options.addArguments("--remote-debugging-port=9222");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
