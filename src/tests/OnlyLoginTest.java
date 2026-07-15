package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class OnlyLoginTest extends BaseClass {

    LoginPage login;

    @BeforeMethod
    public void setUp() {

        launchBrowser();

        login = new LoginPage();
    }

    @Test
    public void onlyLoginTest() {

        login.openLoginPage();

        boolean result =
                login.login(
                        "madhu0205@gmail.com",
                        "madhu@12345"
                );

        System.out.println("Result = " + result);

        Assert.assertTrue(result);
    }

    @AfterMethod
    public void tearDown() {

        closeBrowser();
    }
}