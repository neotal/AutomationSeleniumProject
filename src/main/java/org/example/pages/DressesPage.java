package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;

public class DressesPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By menuButton = By.cssSelector("button[data-qa-id='layout-header-toggle-menu']");
    private By dressCategoryLink = By.xpath("//li[@data-seocategoryid='1066']/a[@data-qa-action='unfold-category']");
    private By specificDressImage = By.cssSelector("img[alt*='ורודה עתיקה']");

    private By sizeMButton = By.xpath("//button[./div[text()='M']]");
    private By addToCartButton = By.cssSelector("button[data-qa-action='add-to-cart']");
    private By priceElement = By.cssSelector("div.money-amount--highlight span.money-amount__main");
    private By cartNotificationDrawer = By.cssSelector("div.add-to-cart-notification__container[role='dialog']");
    private By closeCartNotificationButton = By.cssSelector("button[data-qa-action='close-cart-notification']");
    private By sizeList = By.cssSelector("ul.size-selector-sizes");

    public DressesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ====== OPEN MENU ======
    public void openMenu() {
        // סלקטור נכון – הכפתור עצמו
        By menuButton = By.cssSelector("button[data-qa-id='layout-header-toggle-menu']");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(menuButton));

            // גלילה למרכז המסך
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);

            // לחיצה עם JS Click כדי לעקוף overlay
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

            System.out.println("✔ התפריט נפתח בהצלחה");

        } catch (Exception e) {
            throw new RuntimeException("❌ כשל בפתיחת התפריט: " + e.getMessage());
        }
    }
    public void goToDressesCategory() {
        String dressesUrl = "https://www.zara.com/il/he/woman-dresses-l1066.html?v1=2420896";
        driver.get(dressesUrl);

        // מחכים שהגריד של השמלות יטען
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("section.product-grid")
        ));

        System.out.println("✔ נכנסנו לקטגוריית שמלות");
    }


//     ====== NAVIGATE CATEGORY ======
//    public void goToDressesCategory() {
//        int attempts = 0;
//        boolean clicked = false;
//        By categoryLink = By.cssSelector("li[data-seocategoryid='1066'] > a[data-qa-action='unfold-category']");
//
//        while (!clicked && attempts < 10) {
//            try {
//                WebElement category = driver.findElement(categoryLink);
//
//                // גלילה למרכז המסך
//                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", category);
//
//                // JS click כדי לעקוף overlay
//                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", category);
//
//                clicked = true;
//                Thread.sleep(500); // לחכות לאנימציה
//            } catch (Exception e) {
//                System.out.println("ניסיון " + (attempts + 1) + " ללחוץ על קטגוריה נכשל: " + e.getMessage());
//                ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,50);");
//                try { Thread.sleep(300); } catch (InterruptedException ignored) {}
//            }
//            attempts++;
//        }
//
//        if (!clicked) {
//            throw new RuntimeException("לא הצלחנו ללחוץ על קטגוריית שמלות לאחר 10 ניסיונות");
//        }
//    }



    // ====== SELECT DRESS ======
    public void selectDress() {
        int attempts = 0;
        boolean clicked = false;

        // לוקייטור של כל הפריטים בשורה הראשונה
        By firstRowItems = By.cssSelector(
                "#main > div > div.product-groups > section.product-grid.product-grid--is-zoom1 > ul > li:nth-child(1) > ul:nth-child(1) > li img"
        );

        while (!clicked && attempts < 20) {
            List<WebElement> images = driver.findElements(firstRowItems);

            if (images.size() >= 3) {
                WebElement thirdItem = images.get(2); // הפריט השלישי בשורה הראשונה

                try {
                    // גלילה למרכז המסך
                    ((JavascriptExecutor) driver).executeScript(
                            "arguments[0].scrollIntoView({block:'center'});", thirdItem
                    );

                    // לחיצה עם JS כדי לעקוף overlay
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", thirdItem);

                    clicked = true;

                } catch (Exception e) {
                    // אם הלחיצה לא מצליחה, גלילה קלה למטה ונסיון נוסף
                    ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 200);");
                    try { Thread.sleep(300); } catch (InterruptedException ignored) {}
                }

            } else {
                // אם עדיין אין 3 פריטים בשורה, גלילה והמתנה
                ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 400);");
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            }

            attempts++;
        }

        if (!clicked) {
            throw new RuntimeException("❌ לא נמצא הפריט השלישי בשורה הראשונה גם אחרי 20 ניסיונות גלילה");
        }
    }




    // ====== SELECT SIZE ======
    public void selectSizeM() {
        wait.until(ExpectedConditions.elementToBeClickable(sizeMButton)).click();
        // מחכים שה‑UL של המידות ייעלם
        wait.until(ExpectedConditions.invisibilityOfElementLocated(sizeList));
    }

    // ====== ADD TO CART ======
    public void addToCart() {
        // 🔹 קליק להוספה לסל
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

        // 🔹 בוחרים מידה
        selectSizeM();

        // 🔹 קליק נוסף להוספה
        addBtn = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

        // 🔹 מחכים שה‑Drawer יופיע
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartNotificationDrawer));

        // 🔹 לנסות לסגור את ה‑Drawer אם יש כפתור
        try {
            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-qa-action='close-cart-notification']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeBtn);
        } catch (TimeoutException e) {
            System.out.println("כפתור הסגירה לא נמצא – ממשיכים בלי סגירה");
        }
    }


    // ====== GET PRICE ======
    public double getPrice() {
        String text = (String)((JavascriptExecutor) driver)
                .executeScript(
                        "return document.querySelector('div.money-amount--highlight span.money-amount__main').innerText;"
                );
        text = text.replace("₪", "").replace(",", "").trim();
        return Double.parseDouble(text);
    }




    // ====== ADD DRESS TO CART FULL FLOW ======
    public Map.Entry<String, Double> addDressToCart() {
        //openMenu();

        goToDressesCategory();
        selectDress();

        String name = "שמלת מעוצבת";


        addToCart();
        double price = getPrice();
        System.out.println(price);
        System.out.println(name);

        return new AbstractMap.SimpleEntry<>(name, price);
    }
}
