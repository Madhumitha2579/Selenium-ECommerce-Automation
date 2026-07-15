package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import utils.ConfigReader;

import java.time.Duration;

public class BaseClass {

    public static WebDriver driver;

    ConfigReader config = new ConfigReader();

    public void launchBrowser() {

        String browser =
                config.getData("browser");

        if (browser.equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();

            driver = new ChromeDriver();

        }
        else if (browser.equalsIgnoreCase("edge")) {

            WebDriverManager.edgedriver().setup();

            driver = new EdgeDriver();

        }
        else {

            System.out.println(
                    "Invalid browser in config.properties"
            );

            return;
        }

        driver.manage().window().maximize();

        driver.manage()
                .timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.get(
                config.getData("url")
        );

        removeAds();
    }

    // New Common Ad Removal Method
    public static void removeAds() {

        try {

            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            js.executeScript(
                    "document.querySelectorAll('iframe').forEach(e=>e.remove())"
            );

            js.executeScript(
                    "document.querySelectorAll('[id*=aswift]').forEach(e=>e.remove())"
            );

            js.executeScript(
                    "document.querySelectorAll('[id*=google_ads]').forEach(e=>e.remove())"
            );

        }
        catch (Exception e) {

            System.out.println("Ads removal skipped.");
        }
    }

    public void dismissBrowserPopups() {

        try {

            new Actions(driver)
                    .sendKeys(Keys.ESCAPE)
                    .perform();

            removeAds();

            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            js.executeScript(
                    "document.querySelectorAll('[style*=\"z-index\"]').forEach(e => {" +
                            "if(window.getComputedStyle(e).position==='fixed')" +
                            "e.remove();" +
                            "});"
            );

        } catch (Exception e) {

            System.out.println("Popup removal skipped.");

        }
    }

    public void closeBrowser() {

        if (driver != null) {

            driver.quit();
        }
    }
}