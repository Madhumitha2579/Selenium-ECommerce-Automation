package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import pages.CheckoutPage;
import pages.PaymentPage;

public class PaymentTest extends BaseClass {

    LoginPage login;
    ProductPage product;
    CartPage cart;
    CheckoutPage checkout;
    PaymentPage payment;

    @BeforeMethod
    public void setUp() {

        launchBrowser();

        login = new LoginPage();
        product = new ProductPage();
        cart = new CartPage();
        checkout = new CheckoutPage();
        payment = new PaymentPage();
    }

    @Test
    public void paymentFlowTest() {

        System.out.println("========== PAYMENT FLOW STARTED ==========");

        System.out.println("STEP 1 - Opening Login Page");
        login.openLoginPage();

        System.out.println("STEP 2 - Logging In");

        boolean loginResult =
                login.login(
                        "madhu0205@gmail.com",
                        "madhu@12345"
                );

        System.out.println("Login Result = " + loginResult);

        Assert.assertTrue(
                loginResult,
                "Login Failed"
        );

        System.out.println("STEP 3 - Opening Products Page");
        product.openProductsPage();

        System.out.println("STEP 4 - Adding Product To Cart");

        boolean addProductResult =
                product.addFirstProductToCart();

        System.out.println(
                "Add Product Result = " +
                        addProductResult
        );

        Assert.assertTrue(
                addProductResult,
                "Add Product Failed"
        );

        System.out.println("STEP 5 - Validating Cart");

        boolean cartResult =
                cart.validateCart();

        System.out.println(
                "Cart Validation Result = " +
                        cartResult
        );

        Assert.assertTrue(
                cartResult,
                "Cart Validation Failed"
        );

        System.out.println("STEP 6 - Proceeding To Checkout");

        boolean checkoutResult =
                checkout.proceedToCheckout();

        System.out.println(
                "Checkout Result = " +
                        checkoutResult
        );

        Assert.assertTrue(
                checkoutResult,
                "Checkout Failed"
        );

        System.out.println("STEP 7 - Clicking Place Order");

        checkout.clickPlaceOrder();

        System.out.println("STEP 8 - Completing Payment");

        boolean paymentResult =
                payment.completePayment();

        System.out.println(
                "Payment Result = " +
                        paymentResult
        );

        Assert.assertTrue(
                paymentResult,
                "Payment Failed"
        );

        System.out.println("🎉 PAYMENT FLOW COMPLETED SUCCESSFULLY");
    }

    @AfterMethod
    public void tearDown() {

        closeBrowser();
    }
}