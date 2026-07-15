package pages;

import base.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class PaymentPage {

    WebDriver driver;
    WebDriverWait wait;

    public PaymentPage() {

        this.driver = BaseClass.driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(100));
    }

    By nameOnCard =
            By.name("name_on_card");

    By cardNumber =
            By.name("card_number");

    By cvc =
            By.name("cvc");

    By expiryMonth =
            By.name("expiry_month");

    By expiryYear =
            By.name("expiry_year");

    By payAndConfirmBtn =
            By.id("submit");

    By orderPlacedHeader =
            By.xpath("//b[contains(text(),'Order Placed')]");

    public boolean completePayment() {

        try {

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(nameOnCard)
            ).sendKeys("Test User");

            driver.findElement(cardNumber)
                    .sendKeys("4111111111111111");

            driver.findElement(cvc)
                    .sendKeys("123");

            driver.findElement(expiryMonth)
                    .sendKeys("12");

            driver.findElement(expiryYear)
                    .sendKeys("2028");

            BaseClass.removeAds();

            WebElement payBtn =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    payAndConfirmBtn
                            )
                    );

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            payBtn
                    );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            orderPlacedHeader
                    )
            );

            System.out.println("✅ Payment completed successfully");
            System.out.println("✅ Order placed successfully");

            return true;

        } catch (Exception e) {

            System.out.println("❌ Payment / Order failed");

            e.printStackTrace();

            return false;
        }
    }
}