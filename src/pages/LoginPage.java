package pages;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;


    public LoginPage() {

        this.driver = BaseClass.driver;

        this.wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(20));
    }

    By loginLink =
            By.xpath("//a[contains(text(),'Signup / Login')]");

    By emailInput =
            By.xpath("//input[@data-qa='login-email']");

    By passwordInput =
            By.xpath("//input[@data-qa='login-password']");

    By loginButton =
            By.xpath("//button[@data-qa='login-button']");

    By loggedInText =
            By.xpath("//a[contains(text(),'Logged in as')]");

    By loginError =
            By.xpath("//p[contains(text(),'incorrect')]");

    public void openLoginPage() {

        driver.get("https://automationexercise.com");

        BaseClass.removeAds();

        wait.until(
                ExpectedConditions.elementToBeClickable(loginLink)
        ).click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        emailInput
                )
        );
    }

    public boolean login(String email,
                         String password) {

        try {

            WebElement emailBox =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(emailInput)
                    );

            emailBox.clear();
            emailBox.sendKeys(email);

            WebElement passwordBox =
                    driver.findElement(passwordInput);

            passwordBox.clear();
            passwordBox.sendKeys(password);

            BaseClass.removeAds();

            WebElement loginBtn =
                    driver.findElement(loginButton);

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            loginBtn
                    );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(loggedInText)
            );

            System.out.println("✅ Login Successful");

            return true;

        } catch (Exception e) {

            System.out.println("❌ Login Failed");

            e.printStackTrace();

            return false;
        }
    }

    public boolean isLoginErrorDisplayed() {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(loginError)
            ).isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }
}