package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;

public class KnitwearPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By cartNotificationDrawer = By.cssSelector("div.add-to-cart-notification__container[role='dialog']");
    private By menuButton = By.cssSelector("button[data-qa-id='layout-header-toggle-menu']");
    private By knitwearCategoryLink = By.xpath("//li[@data-seocategoryid='1152']/a[./span[text()='סריגים']]");

    // 🔹 סריג: ז'קט סריג ויסקוס מינק עם קפוצ'ון
    private By knitImage = By.cssSelector("img[alt*='ז\\'קט בומבר אפור פחם']");
    private By addToCartButton = By.cssSelector("button[data-qa-action='add-to-cart']");
    private By sizeSButton = By.xpath("//button[contains(@class,'size-selector-sizes-size__button')][.//div[text()='S']]");
    private By priceElement = By.cssSelector("div.money-amount--highlight span.money-amount__main");

    public KnitwearPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ====== Open Menu ======
    public void openMenu() {
        WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(menuButton));
        int attempts = 0;
        boolean clicked = false;

        while (!clicked && attempts < 5) {
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", menu);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", menu);
                clicked = true;
            } catch (ElementClickInterceptedException e) {
                System.out.println("לחיצה על התפריט נחסמה, מנסים נקודה בטוחה במסך...");
                ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 50);");
                ((JavascriptExecutor) driver).executeScript("document.body.click();");
                try { Thread.sleep(300); } catch (InterruptedException ignored) {}
            }
            attempts++;
        }

        if (!clicked) throw new RuntimeException("לא הצלחנו ללחוץ על כפתור התפריט לאחר מספר ניסיונות");
    }

    // ====== ניווט לקטגוריית סריגים ======
    public void goToKnitwearCategory() {
        WebElement knitwearLink = wait.until(ExpectedConditions.elementToBeClickable(knitwearCategoryLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", knitwearLink);
    }

    // ====== בחירת הסריג ======
    public void selectKnit() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // לוקייטור לכל הפריטים בשורה (לפי מה שסיפקת)
        By productRow = By.cssSelector("#main > div > div.product-groups > section.product-grid.product-grid--is-zoom1 > ul > li:nth-child(3) > ul:nth-child(1) > li img");

        // מחכה עד שיש לפחות 3 תמונות
        List<WebElement> images = wait.until(driver -> {
            List<WebElement> list = driver.findElements(productRow);
            return (list.size() >= 3) ? list : null;
        });

        WebElement thirdImage = images.get(1); // הפריט השלישי ברשימה

        // גלילה למרכז המסך
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", thirdImage);

        // קליק יציב עם WebDriverWait
        wait.until(ExpectedConditions.elementToBeClickable(thirdImage)).click();

    }


    // ====== לחיצה על Add to Cart עם Retry ======
    public void addToCart() {
        int attempts = 0;
        boolean clicked = false;

        while (!clicked && attempts < 5) {
            try {
                WebElement addButton = wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButton));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addButton);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addButton);
                clicked = true;
            } catch (TimeoutException | ElementClickInterceptedException e) {
                System.out.println("לא הצלחנו ללחוץ על Add to Cart, מנסים שוב...");
                ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 100);");
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            }
            attempts++;
        }

        if (!clicked) throw new RuntimeException("לא הצלחנו ללחוץ על כפתור Add to Cart לאחר מספר ניסיונות");
    }

    // ====== בחירת מידה Size S עם Retry ======
    public void selectSizeS() {
        int attempts = 0;
        boolean clicked = false;

        while (!clicked && attempts < 5) {
            try {
                WebElement sizeS = wait.until(ExpectedConditions.elementToBeClickable(sizeSButton));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", sizeS);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", sizeS);
                clicked = true;
            } catch (TimeoutException | ElementClickInterceptedException e) {
                System.out.println("לא הצלחנו ללחוץ על כפתור S, מנסים שוב...");
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            }
            attempts++;
        }

        if (!clicked) throw new RuntimeException("לא הצלחנו ללחוץ על כפתור S לאחר מספר ניסיונות");
    }

    public double getPrice() {
        String text = (String)((JavascriptExecutor) driver)
                .executeScript(
                        "return document.querySelector('div.money-amount--highlight span.money-amount__main').innerText;"
                );
        text = text.replace("₪", "").replace(",", "").trim();
        return Double.parseDouble(text);
    }


    // ====== FLOW מלא להוספת הסריג לסל ======
    public Map.Entry<String, Double> addKnitToCart() {
        openMenu();
        goToKnitwearCategory();
        selectKnit();
        // עכשיו אפשר לקרוא את המחיר בבטחה
        double price = getPrice();
        String name = "ז'קט סריג ויסקוס מינק עם קפוצ'ון";

        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        addBtn.click();      // פותח בורר מידות
        selectSizeS();

        System.out.println(price);
        System.out.println(name);

        return new AbstractMap.SimpleEntry<>(name, price);
    }
}
