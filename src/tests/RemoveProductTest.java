package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.ProductPage;
import pages.CartPage;

public class RemoveProductTest extends BaseClass {

    ProductPage product;
    CartPage cart;

    @BeforeMethod
    public void setUp() {

        launchBrowser();

        product = new ProductPage();
        cart = new CartPage();
    }

    @Test
    public void removeProductFromCartTest() {

        product.openProductsPage();

        Assert.assertTrue(
                product.addFirstProductToCart(),
                "Add Product Failed"
        );

        Assert.assertTrue(
                cart.removeProductFromCart(),
                "Remove Product Failed"
        );

        System.out.println(
                "✅ Remove Product Validation Passed"
        );
    }

    @AfterMethod
    public void tearDown() {

        closeBrowser();
    }
}