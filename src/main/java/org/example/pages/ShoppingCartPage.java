package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShoppingCartPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private By cartLink = By.cssSelector("a[data-qa-id='layout-header-go-to-cart']"); // הכפתור של "סל"
    private By cartTotalSelector = By.cssSelector("span.order-totals-table-total__amount span.money-amount__main");
    private By proceedToCheckoutButton = By.cssSelector("button[data-qa-id='go-to-checkout-button']");


    public ShoppingCartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // הולך לסל הקניות ומחזיר את הסכום הכולל מהאתר
    public double getCartTotal() {
        // לחיצה על כפתור הסל
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
        addAnotherCoat(); // הוספת מעיל נוסף לסל
        // המתנה עד שהסכום יופיע
        WebElement totalElement = wait.until(ExpectedConditions.visibilityOfElementLocated(cartTotalSelector));

        // הסרת סימן שקל + פסיקים
        String text = totalElement.getText().replace("₪", "").replace(",", "").trim();

        return Double.parseDouble(text);
    }
    public void proceedToCheckout() {
        // שלב 1 – כפתור "המשך" מתוך הסל
        By continueButton = By.cssSelector("button[data-qa-id='shop-continue']");
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();

        // שלב 2 – המתנה שהמסך החדש נטען לחלוטין
        By guestLink = By.cssSelector("a.continue-as-guest-link");
        wait.until(ExpectedConditions.elementToBeClickable(guestLink)).click();
    }
    public void addAnotherCoat() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By plusButton = By.cssSelector(
                "#main > div > div:nth-child(2) > div > div > div > ul > li:nth-child(1) > div.shop-cart-item__details > div.shop-cart-item__details-container > div > div.zds-quantity-selector > div.zds-quantity-selector__increase"
        );

        // מחכים שהכפתור יהיה לחיץ
        WebElement plus = wait.until(ExpectedConditions.elementToBeClickable(plusButton));

        // גלילה למרכז הכפתור (מונע חוסמות של אלמנטים אחרים)
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", plus);

        // לחיצה על הכפתור
        plus.click();
    }





}
