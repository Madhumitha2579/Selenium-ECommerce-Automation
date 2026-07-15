package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.SignupPage;

public class SignupDataDrivenTest extends BaseClass {

    SignupPage signup;

    @BeforeMethod
    public void setUp() {

        launchBrowser();

        signup = new SignupPage();
    }

    @Test(
            dataProvider = "signupData",
            dataProviderClass = SignupDataProvider.class
    )

    public void signupTest(
            String name,
            String email
    ) {

        signup.openSignupPage();

        signup.startSignup(
                name,
                email
        );

        if(signup.isExistingUserErrorDisplayed()) {

            System.out.println(
                    "⚠ Existing User : " + email
            );

            Assert.fail(
                    "Email already exists"
            );
        }

        boolean result =
                signup.fillAccountDetails();

        System.out.println(
                "Name : " + name +
                        " Email : " + email +
                        " Result : " + result
        );

        Assert.assertTrue(
                result,
                "Signup Failed"
        );

        System.out.println(
                "✅ Signup Passed"
        );
    }

    @AfterMethod
    public void tearDown() {

        closeBrowser();
    }
}