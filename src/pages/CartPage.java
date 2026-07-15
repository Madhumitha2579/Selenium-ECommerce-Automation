package pages;

import base.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage() {

        this.driver = BaseClass.driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By cartMenu =
            By.xpath("//a[text()=' Cart']");

    By cartTable =
            By.id("cart_info_table");

    By productRow =
            By.xpath("//tr[contains(@id,'product')]");

    By priceColumn =
            By.xpath("//td[@class='cart_price']");

    By quantityColumn =
            By.xpath("//td[@class='cart_quantity']");

    By quantityValue =
            By.xpath("//td[@class='cart_quantity']/button");

    By deleteProductBtn =
            By.xpath("//a[@class='cart_quantity_delete']");

    By emptyCartMessage =
            By.xpath("//b[text()='Cart is empty!']");

    public boolean validateCart() {

        try {

            BaseClass.removeAds();

            WebElement cartBtn =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(cartMenu)
                    );

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            cartBtn
                    );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(cartTable)
            );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(productRow)
            );

            boolean productExists =
                    driver.findElement(productRow).isDisplayed();

            boolean priceExists =
                    driver.findElement(priceColumn).isDisplayed();

            boolean quantityExists =
                    driver.findElement(quantityColumn).isDisplayed();

            return productExists &&
                    priceExists &&
                    quantityExists;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean validateQuantity(int expectedQty) {

        try {

            BaseClass.removeAds();

            WebElement cartBtn =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(cartMenu)
                    );

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            cartBtn
                    );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(cartTable)
            );

            String actualQty =
                    driver.findElement(quantityValue)
                            .getText()
                            .trim();

            System.out.println("Expected Qty : " + expectedQty);
            System.out.println("Actual Qty : " + actualQty);

            return actualQty.equals(
                    String.valueOf(expectedQty)
            );

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean removeProductFromCart() {

        try {

            BaseClass.removeAds();

            WebElement cartBtn =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(cartMenu)
                    );

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            cartBtn
                    );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(deleteProductBtn)
            );

            driver.findElement(deleteProductBtn).click();

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)
            );

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}