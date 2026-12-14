package com.toolshop.tests;

import com.toolshop.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.toolshop.pages.CartPage;
import com.toolshop.pages.HomePage;
import com.toolshop.pages.NavBar;
import com.toolshop.pages.ProductPage;

/** CRUD on the shopping cart. Each run has its own cart, so shared demo data is not touched. */
public class CartCrudTest extends BaseTest {

    @Test
    public void createReadUpdateDeleteCartItem() {
        HomePage home = new HomePage(driver);
        home.search("Pliers");
        String product = home.openFirstInStockProduct();

        // Create
        new ProductPage(driver).addToCart();
        new NavBar(driver).openCart();

        // Read
        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.productName().contains(product), cart.productName());
        Assert.assertEquals(cart.quantity(), 1);

        // Update (refresh proves the change was saved)
        cart.updateQuantity(3);
        driver.navigate().refresh();
        Assert.assertEquals(cart.quantity(), 3);

        // Delete
        cart.removeProduct();
        Assert.assertTrue(cart.isEmpty(), "Cart is not empty");
    }
}
