package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.*;

public class CheckoutTest extends BaseClass {

    LoginPage login;
    ProductPage product;
    CartPage cart;
    CheckoutPage checkout;

    @BeforeMethod
    public void setUp() {

        launchBrowser();

        login = new LoginPage();
        product = new ProductPage();
        cart = new CartPage();
        checkout = new CheckoutPage();
    }

    @Test
    public void proceedToCheckoutTest() {

        login.openLoginPage();

        Assert.assertTrue(
                login.login(
                        "madhu0205@gmail.com",
                        "madhu@12345"
                ),
                "Login Failed"
        );

        product.openProductsPage();

        Assert.assertTrue(
                product.addFirstProductToCart(),
                "Add Product Failed"
        );

        Assert.assertTrue(
                cart.validateCart(),
                "Cart Validation Failed"
        );

        Assert.assertTrue(
                checkout.proceedToCheckout(),
                "Checkout Failed"
        );

        System.out.println(
                "✅ Checkout Test Passed"
        );
    }

    @AfterMethod
    public void tearDown() {

        closeBrowser();
    }
}