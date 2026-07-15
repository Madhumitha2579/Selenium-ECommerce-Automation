package pages;

import base.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class CheckoutPage extends BaseClass {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage() {

        this.driver = BaseClass.driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(100));
    }

    By proceedToCheckoutBtn =
            By.xpath("//a[contains(text(),'Proceed To Checkout')]");

    By addressSection =
            By.xpath("//h2[contains(text(),'Address Details')]");

    By placeOrderBtn =
            By.xpath("//a[contains(text(),'Place Order')]");

    public boolean proceedToCheckout() {

        try {

            BaseClass.removeAds();

            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            proceedToCheckoutBtn
                    )
            ).click();

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            addressSection
                    )
            );

            System.out.println(
                    "✅ Checkout completed successfully"
            );

            return true;

        } catch (Exception e) {

            System.out.println(
                    "❌ Checkout failed"
            );

            e.printStackTrace();

            return false;
        }
    }

    public void clickPlaceOrder() {

        try {

            BaseClass.removeAds();

            WebElement placeOrder =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    placeOrderBtn
                            )
                    );

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            placeOrder
                    );

            System.out.println(
                    "✅ Place Order Clicked"
            );

        } catch (Exception e) {

            System.out.println(
                    "❌ Place Order Click Failed"
            );

            e.printStackTrace();
        }
    }
}