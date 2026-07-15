package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class HomePage {
    WebDriver driver;
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    By loggedInText = By.xpath("//a[contains(text(),'Logged in as')]");
    public boolean isUserLoggedIn() {
        return driver.findElements(loggedInText).size() > 0;
    }
}
