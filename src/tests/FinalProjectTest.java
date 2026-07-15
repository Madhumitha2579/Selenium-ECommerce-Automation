package tests;

import base.BaseClass;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.*;
import utils.ExtentManager;
import utils.ScreenshotUtil;

import java.util.UUID;

public class FinalProjectTest extends BaseClass {

    LoginPage login;
    SignupPage signup;
    LogoutPage logout;
    ProductPage product;
    CartPage cart;
    CheckoutPage checkout;
    PaymentPage payment;

    ExtentReports extent;
    ExtentTest test;

    @BeforeMethod
    public void setUp() {

        extent = ExtentManager.getInstance();

        test = extent.createTest("Complete Ecommerce Flow Test");

        launchBrowser();

        login = new LoginPage();
        signup = new SignupPage();
        logout = new LogoutPage();
        product = new ProductPage();
        cart = new CartPage();
        checkout = new CheckoutPage();
        payment = new PaymentPage();
    }

    @Test
    public void completeEcommerceFlowTest() throws Exception {

        String email = "auto" + UUID.randomUUID() + "@mail.com";

        // Login Page

        test.info("Opening Login Page");

        login.openLoginPage();

        // Signup

        test.info("Starting Signup Process");

        signup.startSignup("TestUser", email);

        Assert.assertTrue(
                signup.fillAccountDetails(),
                "Signup Failed"
        );

        test.pass("Signup Successful");

        test.pass("Signup Successful");

        String path = ScreenshotUtil.captureScreenshot("Signup");
        test.addScreenCaptureFromPath(path);

        // Logout

        logout.logout();

        test.pass("Logout Successful");

        test.pass("Logout Successful");

        path = ScreenshotUtil.captureScreenshot("Logout");
        test.addScreenCaptureFromPath(path);

        // Login

        login.openLoginPage();

        Assert.assertTrue(
                login.login(email, "Test@123"),
                "Login Failed"
        );

        test.pass("Login Successful");

        test.pass("Login Successful");

        path = ScreenshotUtil.captureScreenshot("Login");
        test.addScreenCaptureFromPath(path);

        // Product

        product.openProductsPage();

        Assert.assertTrue(
                product.addFirstProductToCart(),
                "Add To Cart Failed"
        );

        test.pass("Product Added");

        test.pass("Product Added");

        path = ScreenshotUtil.captureScreenshot("Product");
        test.addScreenCaptureFromPath(path);

        // Cart

        Assert.assertTrue(
                cart.validateCart(),
                "Cart Validation Failed"
        );

        test.pass("Cart Validated");

        test.pass("Cart Validated");

        path = ScreenshotUtil.captureScreenshot("Cart");
        test.addScreenCaptureFromPath(path);

        // Checkout

        Assert.assertTrue(
                checkout.proceedToCheckout(),
                "Checkout Failed"
        );

        test.pass("Checkout Completed");

        test.pass("Checkout Completed");

        path = ScreenshotUtil.captureScreenshot("Checkout");
        test.addScreenCaptureFromPath(path);

        // Payment

        checkout.clickPlaceOrder();

        Assert.assertTrue(
                payment.completePayment(),
                "Payment Failed"
        );

        test.pass("Payment Successful");

        test.pass("Payment Successful");

        path = ScreenshotUtil.captureScreenshot("Payment");
        test.addScreenCaptureFromPath(path);

        test.pass("Complete Test Passed");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {

            try {

                String path =
                        ScreenshotUtil.captureScreenshot(
                                result.getName()
                        );

                test.fail(result.getThrowable());

                test.addScreenCaptureFromPath(path);

            }

            catch (Exception e) {

                e.printStackTrace();
            }
        }

        extent.flush();

        closeBrowser();
    }
}