package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.List;

public class ShirtPage {


    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;
    // === Locators ===
    private By logoZara = By.cssSelector("#theme-app > div > div > header > div.layout-header-logo.layout-header-std__logo > a");
    private By menuButton = By.cssSelector("#theme-app > div > div > header > button ");
    private By shirtsCategory = By.cssSelector("#tabs-907-tabpanel-1881757 > ul > li:nth-child(20) > a ");
    private By shirtsImages = By.cssSelector("#main div.product-groups img"); // תמונות החולצות

    // כפתור "משובץ"
    private By filterButton = By.cssSelector("#theme-app > div > div > header > div > div.category-topbar.products-category-view__category-topbar > div > nav > div > ul > li:nth-child(4) > div > a");

    public ShirtPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actions = new Actions(driver);
    }

    // === צילום מסך ===
    private void takeScreenshot(String fileName) {
        try {
            // 1️⃣ יצירת תיקיית screenshots אם היא לא קיימת
            File screenshotsDir = new File("screenshots");
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdir();
            }

            // 2️⃣ צילום המסך
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // 3️⃣ יצירת קובץ יעד בתוך התיקייה
            File dest = new File(screenshotsDir, fileName);

            // 4️⃣ העתקת קובץ הצילום לתיקייה
            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);

            System.out.println("✔ צילום מסך נשמר ב: " + dest.getAbsolutePath());

        } catch (Exception e) {
            throw new RuntimeException("❌ שגיאה בצילום המסך: " + e.getMessage());
        }
    }


    // === לחיצה על לוגו ===
    public void clickLogo() {
        WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(logoZara));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", logo);
    }

    // === פתיחת תפריט ===
    public void openMenu() {
        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(menuButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", menu);
    }

    // === כניסה לקטגוריית חולצות ===
    public void goToShirts() {
        String dressesUrl = "https://www.zara.com/il/he/woman-shirts-l1217.html?v1=2420369";
        driver.get(dressesUrl);

        // מחכים שהגריד של השמלות יטען
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("section.product-grid")
        ));

        System.out.println("✔ נכנסנו לקטגוריית חולצות");
    }

    // === לחיצה על המיון והמתנה לעדכון החולצות ===
    public void clickFilter() {

        // 1️⃣ צילום ה־src של התמונה הראשונה לפני המיון
        List<WebElement> beforeImages = driver.findElements(shirtsImages);
        if (beforeImages.isEmpty()) {
            throw new RuntimeException("לא נמצאו תמונות חולצות לפני המיון!");
        }
        String firstSrcBefore = beforeImages.get(0).getAttribute("src");

        // 2️⃣ חיפוש כפתור "משובץ" לפי טקסט — הכי יציב
        WebElement plaid = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(), 'לבנים')]")
        ));

        // 3️⃣ גלילה ולחיצה אמיתית
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", plaid);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", plaid);

        // 4️⃣ המתנה לכך שהתמונות בדף באמת התחלפו
        wait.until(driver -> {
            List<WebElement> afterImages = driver.findElements(shirtsImages);
            if (afterImages.isEmpty()) return false;
            String firstSrcAfter = afterImages.get(0).getAttribute("src");

            return !firstSrcAfter.equals(firstSrcBefore);
        });
    }






    // === FLOW מלא ===
    public void shirtsFlow() {

        clickLogo();        // לוחץ לוגו
        //openMenu();        // פותח תפריט
        goToShirts();      // נכנס לחולצות

        takeScreenshot("beforeFilter.png"); // צילום ראשון

        clickFilter(); // לוחץ על משובץ

        takeScreenshot("afterFilter.png"); // צילום שני
    }
}
