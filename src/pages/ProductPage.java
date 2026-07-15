package pages;

import base.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;


    public ProductPage() {

        this.driver = BaseClass.driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Existing Locators
    By productsMenu =
            By.xpath("//a[text()=' Products']");

    By firstAddToCartBtn =
            By.xpath("(//a[contains(@class,'add-to-cart')])[1]");

    By addedPopup =
            By.xpath("//div[@class='modal-content']");

    By addedMsg =
            By.xpath("//p[contains(text(),'Your product has been added to cart')]");

    By continueShoppingBtn =
            By.xpath("//button[text()='Continue Shopping']");

    // Quantity Testing Locators
    By firstViewProduct =
            By.xpath("(//a[text()='View Product'])[1]");

    By quantityBox =
            By.id("quantity");

    By addToCartDetailsBtn =
            By.xpath("//button[contains(@class,'cart')]");

    public void openProductsPage() {

        BaseClass.removeAds();

        wait.until(
                ExpectedConditions.elementToBeClickable(productsMenu)
        ).click();
    }

    // Existing Add To Cart Flow
    public boolean addFirstProductToCart() {

        try {

            BaseClass.removeAds();

            ((JavascriptExecutor) driver)
                    .executeScript("window.scrollBy(0,1000)");

            Thread.sleep(2000);

            WebElement addBtn =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    firstAddToCartBtn
                            )
                    );

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].scrollIntoView({block:'center'});",
                            addBtn
                    );

            Thread.sleep(1000);

            BaseClass.removeAds();

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            addBtn
                    );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            addedPopup
                    )
            );

            boolean success =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    addedMsg
                            )
                    ).isDisplayed();

            BaseClass.removeAds();

            WebElement continueBtn =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    continueShoppingBtn
                            )
                    );

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            continueBtn
                    );

            return success;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // Quantity Testing Flow
    public boolean addProductWithQuantity(int quantity) {

        try {

            BaseClass.removeAds();

            WebElement viewProduct =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    firstViewProduct
                            )
                    );

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].scrollIntoView({block:'center'});",
                            viewProduct
                    );

            Thread.sleep(2000);

            BaseClass.removeAds();

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            viewProduct
                    );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            quantityBox
                    )
            );

            WebElement qty =
                    driver.findElement(quantityBox);

            qty.clear();

            qty.sendKeys(
                    String.valueOf(quantity)
            );

            BaseClass.removeAds();

            WebElement addCartBtn =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    addToCartDetailsBtn
                            )
                    );

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            addCartBtn
                    );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            addedPopup
                    )
            );

            BaseClass.removeAds();

            WebElement continueBtn =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    continueShoppingBtn
                            )
                    );

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            continueBtn
                    );

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }

    }
}