package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.CartPage;
import pages.ProductPage;

public class ProductQuantityTest extends BaseClass {

    ProductPage product;
    CartPage cart;

    @BeforeMethod
    public void setUp() {

        launchBrowser();

        product = new ProductPage();
        cart = new CartPage();
    }

    @Test
    public void verifyQuantityUpdateTest() {

        product.openProductsPage();

        Assert.assertTrue(
                product.addProductWithQuantity(4),
                "Product Add Failed"
        );

        Assert.assertTrue(
                cart.validateQuantity(4),
                "Quantity Validation Failed"
        );

        System.out.println(
                "✅ Quantity Validation Passed"
        );
    }

    @AfterMethod
    public void tearDown() {

        closeBrowser();
    }
}