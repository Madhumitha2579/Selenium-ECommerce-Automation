package tests;

import base.BaseClass;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.SignupPage;

import java.util.UUID;
import listeners.TestListener;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)

public class SignupTest extends BaseClass {

    SignupPage signup;

    @BeforeMethod
    public void setUp() {

        launchBrowser();

        signup = new SignupPage();
    }

    @Test(priority = 1)
    public void newUserSignupTest() {

        String email =
                "auto" +
                        UUID.randomUUID() +
                        "@mail.com";

        signup.openSignupPage();

        signup.startSignup(
                "Madhu",
                email
        );

        Assert.assertTrue(
                signup.fillAccountDetails(),
                "New User Signup Failed"
        );

        System.out.println(
                "✅ New User Signup Passed"
        );
    }

    @Test(priority = 2)
    public void existingUserSignupTest() {

        signup.openSignupPage();

        signup.startSignup(
                "Madhu",
                "madhu0205@gmail.com"
        );

        Assert.assertTrue(
                signup.isExistingUserErrorDisplayed(),
                "Existing User Validation Failed"
        );

        System.out.println(
                "✅ Existing User Validation Passed"
        );
    }

    @AfterMethod
    public void tearDown() {

        closeBrowser();
    }
}