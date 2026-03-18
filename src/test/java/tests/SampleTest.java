package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class SampleTest extends BaseTest {

    @Test
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        
        // Verify we are on the inventory page
        new InventoryPage(driver).waitForUrl("inventory.html");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Should be redirected to inventory page");
        
        WebElement inventoryTitle = driver.findElement(By.className("title"));
        Assert.assertEquals(inventoryTitle.getText(), "Products", "Title should match 'Products'");
    }

    @Test
    public void testEndToEndPurchase() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Should be on inventory page");
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.waitForUrl("cart.html");
        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"), "Should be on cart page");
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"), "Product should be in cart");
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.waitForUrl("checkout-step-one.html");
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one.html"), "Should be on checkout step one");
        checkoutPage.enterInformation("John", "Doe", "12345");

        OverviewPage overviewPage = new OverviewPage(driver);
        overviewPage.waitForUrl("checkout-step-two.html");
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two.html"), "Should be on checkout step two");
        String summary = overviewPage.getSummaryText();
        Assert.assertTrue(summary.contains("Payment Information"), "Summary should contain payment info");
        overviewPage.clickFinish();

        new CheckoutCompletePage(driver).waitForUrl("checkout-complete.html");
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-complete.html"), "Should be on checkout complete page");
        WebElement completeHeader = driver.findElement(By.className("complete-header"));
        Assert.assertEquals(completeHeader.getText(), "Thank you for your order!", "Final confirmation message should match");

        // Logout
        inventoryPage.openMenu();
        Sidebar sidebar = new Sidebar(driver);
        sidebar.clickLogout();
        loginPage.waitForUrl("saucedemo.com/");
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com/"), "Should be redirected to login page");
    }

    @Test
    public void testLockedOutUserLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"), "Error message should mention 'locked out'");
    }

    @Test
    public void testPerformanceGlitchUserLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("performance_glitch_user", "secret_sauce");
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products", "Should eventually reach inventory page");
    }
}
