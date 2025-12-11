package org.example;
import java.time.Duration;
import java.util.List;
import java.util.function.Function;


import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import java.util.Set;
import java.util.function.Function;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;

public class Main {
    public static void main(String[] args) {
        // Setup WebDriverManager
        WebDriverManager.chromedriver().setup();
//        shoppingCartTestCase();
//         ShoppingTest st = new ShoppingTest();
//         st.add3ItemToCartTest();
 }
//    public static void shoppingCartTestCase(){
//        WebDriver driver = new ChromeDriver();
//        // Open the demo page
//        driver.get("https://www.zara.com/il/");
//        //WebElement firstProduct = driver.findElement(By.cssSelector(".media-image__wrapper"));
//        //firstProduct.click();
//
//        // יצירת explicit wait של 10 שניות
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        // למצוא את כפתור התפריט עם CSS_SELECTOR
//        WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(
//                By.cssSelector("button[data-qa-id='layout-header-toggle-menu']")
//        ));
//
//        menuButton.click();
//
//        System.out.println("לחצתי על כפתור התפריט!");
//
//        // המתנה עד שהאלמנט של "נשים" יהיה לחיץ
//        WebElement womenCategory = wait.until(ExpectedConditions.elementToBeClickable(
//                By.cssSelector("li[data-categoryid='2420895'] > a.layout-categories-category-wrapper")
//        ));
//
//        // קליק על "נשים"
//        womenCategory.click();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        System.out.println("לחצתי על קטגוריה נשים!");
//
//        // המתנה עד שהאלמנט של התמונה יהיה לחיץ
//        WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(
//                By.cssSelector("img[alt*='סט שמלה בצבע חאקי']") // בוחרים לפי חלק מהalt
//        ));
//        firstProduct.click();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//        // המתנה עד שהכפתור יהיה לחיץ
//        WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(
//                By.cssSelector("button[data-qa-action='add-to-cart']")
//        ));
//
//        // לחיצה על הכפתור
//        addToCartButton.click();
//
//        System.out.println("לחצתי על כפתור 'הוספה לסל' בהצלחה!");
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//        // המתנה עד שהכפתור של מידה M יהיה לחיץ
//        WebElement sizeMButton = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//li[contains(@class,'size-selector-sizes-size')]//div[text()='M']/..")
//        ));
//
//        // לחיצה על הכפתור
//        sizeMButton.click();
//
//        System.out.println("לחצתי על המידה M בהצלחה!");
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//       // המתנה עד שהכפתור סגירה יהיה לחיץ
//        WebElement closeButton = wait.until(ExpectedConditions.elementToBeClickable(
//                By.cssSelector("button.zds-dialog-close-button")
//        ));
//
//        // לחיצה על כפתור הסגירה
//        closeButton.click();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        System.out.println("לחצתי על כפתור הסגירה בהצלחה!");
//        // למצוא את כפתור התפריט עם CSS_SELECTOR
//         menuButton = wait.until(ExpectedConditions.elementToBeClickable(
//                By.cssSelector("button[data-qa-id='layout-header-toggle-menu']")
//        ));
//
//        menuButton.click();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        System.out.println("לחצתי על כפתור התפריט!");
//
//        // מחכים שהקישור של קטגוריה "גברים" יהיה לחיץ
//        WebElement menCategoryLink = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//span[text()='גברים']/ancestor::a[1]")
//        ));
//
//// לחיצה על הקישור
//        menCategoryLink.click();
//
//        System.out.println("לחצתי על קטגוריה 'גברים' בהצלחה!");
//
//    }

}


