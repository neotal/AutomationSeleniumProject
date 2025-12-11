package tests;

import org.example.base.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import pages.DressesPage;
import pages.CheckoutPage;
import pages.CoatsPage;
import pages.KnitwearPage;
import pages.ShoppingCartPage;
import pages.ShirtPage;
import utils.ExcelUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ShoppingTest extends BaseTest {

    @Test
    public void fullShoppingFlow() throws Exception {

        driver.get("https://www.zara.com/il/");

        // נקה cookies
        driver.manage().deleteAllCookies();

        // נקה localStorage ו-sessionStorage
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear();");
        ((JavascriptExecutor) driver).executeScript("window.sessionStorage.clear();");

        // רענן את הדף אחרי הניקוי
        driver.navigate().refresh();

        // עמודי המוצרים
        DressesPage dresses = new DressesPage(driver);
        CoatsPage coats = new CoatsPage(driver);
        KnitwearPage knitwear = new KnitwearPage(driver);
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        // ⭐️ עמוד החולצות החדש ⭐️
        ShirtPage shirts = new ShirtPage(driver);



        // -------- הוספת הפריטים לסל --------
        List<String> itemNames = new ArrayList<>();
        List<Double> itemPrices = new ArrayList<>();

        Map.Entry<String, Double> dress = dresses.addDressToCart();
        itemNames.add(dress.getKey());
        itemPrices.add(dress.getValue());

        Map.Entry<String, Double> coat = coats.addCoatToCart();
        itemNames.add(coat.getKey());
        itemPrices.add(coat.getValue());

        Map.Entry<String, Double> knit = knitwear.addKnitToCart();
        itemNames.add(knit.getKey());
        itemPrices.add(knit.getValue());



        double calculatedTotal = itemPrices.stream().mapToDouble(Double::doubleValue).sum();
        System.out.println("Calculated Total = " + calculatedTotal);

        double cartTotal = cart.getCartTotal();
        System.out.println("Cart Total From Website = " + cartTotal);

        ExcelUtils.writeShoppingExcel(itemNames, itemPrices, calculatedTotal, cartTotal);


        // מעבר למסך פרטי משלוח
        cart.proceedToCheckout();
        CheckoutPage checkout = new CheckoutPage(driver);

        // -------- מילוי פרטים --------
        String firstName = "נעמי";
        String lastName = "טל";
        String address = " אחוזה 12 ";
        String additionalDetails = "קומה 6";
        String city = "רעננה";
        String email = "neomi@gmail.com";
        String phonePrefix = "972";
        String phone = "0521234567";

        checkout.fillFirstName(firstName);
        checkout.fillLastName(lastName);
        checkout.fillAddress(address);
        checkout.fillAdditionalDetails(additionalDetails);
        checkout.fillCity(city);
        checkout.fillEmail(email);
        checkout.fillPhonePrefix(phonePrefix);
        checkout.fillPhone(phone);


        // -------- בדיקות --------
        if(firstName.length() < 2 || firstName.length() > 20)
            System.out.println("First name length invalid: " + firstName.length());

        if(lastName.length() < 2 || lastName.length() > 20)
            System.out.println("Last name length invalid: " + lastName.length());

        if(!address.matches(".*[a-zA-Z].*") || !address.matches(".*\\d.*"))
            System.out.println("Address invalid: must contain letters and numbers");

        if(!email.contains("@"))
            System.out.println("Email invalid: missing @");

        if(!phonePrefix.matches("\\d+"))
            System.out.println("Phone prefix invalid: must contain only digits");

        if(!phone.matches("\\d{4,10}"))
            System.out.println("Phone invalid: must be 4-10 digits");


        // ניתן להחזיר את הלחיצה אם תרצי:
        // checkout.clickContinue();



        System.out.println("First name error = " + checkout.getFirstNameError());
        System.out.println("Last name error = " + checkout.getLastNameError());
        System.out.println("Address error = " + checkout.getAddressError());
        System.out.println("Additional details error = " + checkout.getAdditionalDetailsError());
        System.out.println("Email error = " + checkout.getEmailError());
        System.out.println("City error = " + checkout.getCityError());
        System.out.println("Prefix error = " + checkout.getPhonePrefixError());
        System.out.println("Phone error = " + checkout.getPhoneError());

        // ⭐️ מפעיל את ה־FLOW של החולצות (לוגו → תפריט → חולצות → צילום מסך וכו') ⭐️
        shirts.shirtsFlow();

    }

}
