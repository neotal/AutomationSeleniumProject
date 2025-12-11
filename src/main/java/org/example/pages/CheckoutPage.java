package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;


    // === שדות שמות ===
    private By firstNameField = By.cssSelector("input[name='firstName']");
    private By lastNameField = By.cssSelector("input[name='lastName']");

    // === שדות הכתובת ===
    private By addressField = By.cssSelector("input[name='addressLines[0]']");
    private By additionalDetailsField = By.cssSelector("input[name='addressLines[1]']");
    private By cityField = By.cssSelector("input[name='city']");

    // === טלפון ===
    private By phonePrefixField = By.cssSelector("input[name='phones[0].countryCode']");
    private By phoneField = By.cssSelector("input[name='phones[0].subscriberNumber']");

    // === אימייל ===
    private By emailField = By.cssSelector("input[name='email']");

    // === כפתור המשך ===
    private By continueButton = By.cssSelector("#address-form > div.form__footer > div > section > div > div.layout-shop-footer__continue > button");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    private WebElement get(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    // === מילוי שדות שמות ===
    public void fillFirstName(String firstName) {
        WebElement el = get(firstNameField);
        el.clear();
        el.sendKeys(firstName);
    }

    public void fillLastName(String lastName) {
        WebElement el = get(lastNameField);
        el.clear();
        el.sendKeys(lastName);
    }
    // === מילוי כתובת  ===
    public void fillAddress(String address) {
        WebElement el = get(addressField);
        el.clear();
        el.sendKeys(address);
    }

    public void fillAdditionalDetails(String details) {
        WebElement el = get(additionalDetailsField);
        el.clear();
        el.sendKeys(details);
    }
    public void fillCity(String cityName) {
        WebElement cityInput = get(cityField);

        // ודאו שהשדה נמצא על המסך וניתן להקלדה
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(cityInput));

        // לחיצה ו־focus על השדה
        cityInput.click();
        cityInput.clear();
        cityInput.sendKeys(cityName);

        // מחכים שה‑dropdown יופיע לפחות עם פריט אחד
        By optionsList = By.cssSelector("ul[id^='downshift'] > li");
        WebElement firstOption = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(optionsList));

        // לחיצה על הפריט הראשון עם JS כדי לעקוף overlay/animations
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstOption);
    }




    // === אימייל ===
    public void fillEmail(String email) {
        WebElement el = get(emailField);
        el.clear();
        el.sendKeys(email);
    }
    public void fillPhonePrefix(String prefix) {
        WebElement el = get(phonePrefixField);
        el.clear();
        el.sendKeys(prefix);
    }

    public void fillPhone(String phone) {
        WebElement el = get(phoneField);
        el.clear();
        el.sendKeys(phone);
    }

    public void clickContinue() {
        try {
            WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(continueButton));

            // גלילה לכפתור כדי שיהיה ב־viewport
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", el);

            // המתנה קצרה כדי לאפשר אנימציות
            Thread.sleep(300);

            // לחיצה באמצעות JavaScript כדי להבטיח קליק גם אם overlay או אנימציה קיימים
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);

            // ניתן להוסיף עוד המתנה קצרה אם צריך לוודא שהמעבר לדף הבא הסתיים
            Thread.sleep(500);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while clicking continue", e);
        } catch (TimeoutException e) {
            throw new RuntimeException("כפתור המשך לא נמצא או לא היה קליקבילי", e);
        }
    }


    // === קבלת הודעות שגיאה (לפי המבנה האמיתי של זארה) ===
    private String getErrorFor(By fieldLocator) {
        try {
            WebElement input = get(fieldLocator);

            // כל הודעות השגיאה בזארה מופיעות ב span[aria-live='polite']
            WebElement error = input.findElement(By.xpath("./ancestor::div[contains(@class,'zds-form-group')]//span[@aria-live='polite']"));

            if (error.getText().trim().isEmpty()) return null;
            return error.getText().trim();

        } catch (Exception e) {
            return null;
        }
    }
    public String getFirstNameError() {
        return getErrorFor(firstNameField);
    }

    public String getLastNameError() {
        return getErrorFor(lastNameField);
    }

    public String getAddressError() {
        return getErrorFor(addressField);
    }

    public String getAdditionalDetailsError() {
        return getErrorFor(additionalDetailsField);
    }

    public String getEmailError() {
        return getErrorFor(emailField);
    }

    public String getCityError() {
        return getErrorFor(cityField);
    }

    public String getPhonePrefixError() {
        return getErrorFor(phonePrefixField);
    }

    public String getPhoneError() {
        return getErrorFor(phoneField);
    }
}
