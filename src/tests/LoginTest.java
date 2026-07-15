package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.LoginPage;
import listeners.TestListener;
import org.testng.annotations.Listeners;
@Listeners(TestListener.class)
public class LoginTest extends BaseClass {

    LoginPage login;

    @BeforeMethod
    public void setUp() {

        launchBrowser();

        login = new LoginPage();
    }

    @Test(dataProvider = "loginData",
            dataProviderClass = LoginDataProvider.class)

    public void loginDataDrivenTest(
            String email,
            String password) {

        login.openLoginPage();

        boolean result =
                login.login(
                        email,
                        password
                );

        System.out.println(
                "Email : " + email +
                        " Password : " + password +
                        " Result : " + result
        );

        if(email.equals("madhu0205@gmail.com")
                && password.equals("madhu@12345")) {

            Assert.assertTrue(
                    result,
                    "Valid Login Failed"
            );

            System.out.println(
                    "✅ Valid Login Passed"
            );
        }

        else {

            Assert.assertFalse(
                    result,
                    "Invalid Login Passed"
            );

            System.out.println(
                    "✅ Invalid Login Passed"
            );
        }
    }

    @AfterMethod
    public void tearDown() {

        closeBrowser();
    }
}