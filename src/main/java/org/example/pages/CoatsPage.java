package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;

public class CoatsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ----------------------------
    // לוקייטורים
    // ----------------------------
    private By menuButton = By.cssSelector("button[data-qa-id='layout-header-toggle-menu']");
    private By coatCategoryLink = By.xpath("//li[@data-seocategoryid='1184']/a[./span[text()='מעילים']]");
    private By coatImage = By.cssSelector("img[alt*='מעיל ארוך חום']");    private By sizeSButton = By.xpath("//button[./div[text()='S']]");
    private By addToCartButton = By.cssSelector("button[data-qa-action='add-to-cart']");
    private By priceElement = By.cssSelector("div.money-amount--highlight span.money-amount__main");
    private By cartNotificationDrawer = By.cssSelector("div.add-to-cart-notification__container[role='dialog']");
    private By closeCartNotificationButton = By.cssSelector("button[data-qa-action='close-cart-notification']");

    // ----------------------------
    // קונסטרקטור
    // ----------------------------
    public CoatsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ----------------------------
    // פעולות קטנות
    // ----------------------------
    private void dismissOverlayIfPresent() {
        try {
            List<WebElement> closeButtons = driver.findElements(closeCartNotificationButton);
            if (!closeButtons.isEmpty()) {
                WebElement closeBtn = closeButtons.get(0);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeBtn);
                wait.until(ExpectedConditions.invisibilityOfElementLocated(cartNotificationDrawer));
                System.out.println("סגרנו את חלון האישור בהצלחה");
            } else {
                // לחיצה על נקודה בטוחה במסך אם אין כפתור X
                new Actions(driver).moveByOffset(10, 10).click().perform();
                Thread.sleep(300);
                System.out.println("אין כפתור סגירה – לחצנו על נקודה בטוחה במסך");
            }
        } catch (Exception e) {
            System.out.println("לא הצלחנו לסגור את ה-overlay: " + e.getMessage());
        }
    }

    public void openMenu() {
        WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(menuButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", menu);
        try { Thread.sleep(200); } catch (InterruptedException ignored) {}
    }

    public void goToCoatsCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(coatCategoryLink)).click();
    }


    public void selectSizeS() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(sizeSButton));
        wait.until(ExpectedConditions.elementToBeClickable(sizeSButton)).click();
    }

    public void addToCart() {
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        addBtn.click();
    }

    public double getPrice() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(priceElement)).getText();
        text = text.replace("₪", "").replace(",", "").trim(); // 🚀 הסרת פסיקים
        return Double.parseDouble(text);
    }
    public void selectCoat() {

        // הרשימה הספציפית שאתה רוצה להגיע אליה
        By targetList = By.cssSelector(
                "#main > div > div.product-groups > section.product-grid.product-grid--is-zoom1 > ul > li:nth-child(3) > ul:nth-child(1)"
        );

        // ה־li השלישי בתוך הרשימה
        By thirdItem = By.cssSelector(
                "#main > div > div.product-groups > section.product-grid.product-grid--is-zoom1 > ul > li:nth-child(3) > ul:nth-child(1) > li.product-grid-product._product.product-grid-product--ZOOM1-columns.product-grid-product--2th-column > div.product-grid-product__figure > a > div > div > div > img"
        );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // גלילה הדרגתית עד שהרשימה תופיע
        for (int i = 0; i < 20; i++) {
            if (driver.findElements(targetList).size() > 0) {
                break;
            }
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,400);");
        }

        // אם הרשימה לא נמצאה → זריקת שגיאה
        if (driver.findElements(targetList).isEmpty()) {
            throw new RuntimeException("❌ הרשימה לא נמצאה בדף");
        }

        WebElement list = driver.findElement(targetList);

        // מביאים את הרשימה למרכז המסך
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", list);

        // מוודאים טעינה של ה־li השלישי
        wait.until(ExpectedConditions.presenceOfElementLocated(thirdItem));
        WebElement item = driver.findElement(thirdItem);

        // מגלילים את הפריט למרכז
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", item);

        // מחכים שהוא יהיה לחיץ
        wait.until(ExpectedConditions.elementToBeClickable(item));

        // לחיצה עם JS
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", item);
    }




    // ----------------------------
    // פונקציה מסכמת
    // ----------------------------
    public Map.Entry<String, Double> addCoatToCart() {
        openMenu();
        goToCoatsCategory();
        selectCoat();

        double price = getPrice();
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));

        // 1. פותח בורר מידות
        addBtn.click();

        // 2. בוחר מידה
        selectSizeS();

        // 3. סנכרון - לוודא שהכפתור מוכן
        wait.until(ExpectedConditions.attributeContains(addToCartButton, "aria-label", "הוספה לסל"));

        // 4. לחיצה על הוספה לסל (JavaScript)
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

        // 5. לחיצה שנייה על מנת להוסיף פריט נוסף
        wait.until(ExpectedConditions.elementToBeClickable(addBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

        // 6. סגירת חלון האישור אם קיים
        dismissOverlayIfPresent();

        String name = "מעיל בסגנון X2";
        System.out.println(price);
        System.out.println(name);

        return new AbstractMap.SimpleEntry<>(name, price*2);
    }
}
