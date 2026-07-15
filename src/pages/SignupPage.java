package pages;

import base.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class SignupPage {

    WebDriver driver;
    WebDriverWait wait;

    public SignupPage() {

        this.driver = BaseClass.driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By signupLoginLink =
            By.xpath("//a[text()=' Signup / Login']");

    By nameField =
            By.name("name");

    By emailField =
            By.xpath("//input[@data-qa='signup-email']");

    By signupButton =
            By.xpath("//button[text()='Signup']");

    public void openSignupPage() {

        driver.get("https://automationexercise.com");

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        signupLoginLink
                )
        ).click();
    }

    public void startSignup(String name, String email) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        nameField
                )
        ).sendKeys(name);

        driver.findElement(emailField)
                .sendKeys(email);
        BaseClass.removeAds();
        driver.findElement(signupButton)
                .click();
    }

    public boolean fillAccountDetails() {

        try {

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//b[text()='Enter Account Information']")
                    )
            );

            driver.findElement(By.id("id_gender1")).click();

            driver.findElement(By.id("password"))
                    .sendKeys("Test@123");

            new Select(driver.findElement(By.id("days")))
                    .selectByValue("10");

            new Select(driver.findElement(By.id("months")))
                    .selectByValue("5");

            new Select(driver.findElement(By.id("years")))
                    .selectByValue("1998");

            driver.findElement(By.id("first_name"))
                    .sendKeys("Test");

            driver.findElement(By.id("last_name"))
                    .sendKeys("User");

            driver.findElement(By.id("address1"))
                    .sendKeys("Chennai");

            new Select(driver.findElement(By.id("country")))
                    .selectByVisibleText("India");

            driver.findElement(By.id("state"))
                    .sendKeys("Tamil Nadu");

            driver.findElement(By.id("city"))
                    .sendKeys("Chennai");

            driver.findElement(By.id("zipcode"))
                    .sendKeys("600001");

            driver.findElement(By.id("mobile_number"))
                    .sendKeys("9999999999");

            WebElement createBtn =
                    driver.findElement(
                            By.xpath("//button[text()='Create Account']")
                    );

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].scrollIntoView(true);",
                            createBtn
                    );

            BaseClass.removeAds();

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            createBtn
                    );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//b[text()='Account Created!']")
                    )
            );

            WebElement continueBtn =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    By.xpath("//a[text()='Continue']")
                            )
                    );
            BaseClass.removeAds();
            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            continueBtn
                    );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//a[contains(text(),'Logged in as')]")
                    )
            );

            return true;

        } catch (Exception e) {

            System.out.println("❌ Signup flow broke");
            e.printStackTrace();

            return false;
        }
    }

    public boolean isExistingUserErrorDisplayed() {

        try {

            WebElement errorMsg =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    By.xpath("//p[contains(text(),'Email Address already exist!')]")
                            )
                    );

            return errorMsg.isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }
}