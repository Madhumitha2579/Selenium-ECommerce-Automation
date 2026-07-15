package pages;
import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class LogoutPage {
    WebDriverWait wait = new WebDriverWait(
            BaseClass.driver,
            Duration.ofSeconds(20)
    );
    public void logout() {
        if (BaseClass.driver.getCurrentUrl().contains("account_created")) {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[text()='Continue']")
            )).click();
        }
        wait.until(ExpectedConditions.urlContains("automationexercise.com"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(text(),'Logout')]")
        ));
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(),'Logout')]")
        )).click();
        System.out.println("✅ Logout successful");
    }
}
