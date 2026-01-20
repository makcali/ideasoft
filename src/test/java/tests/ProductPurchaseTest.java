package tests;


import base.BaseTest;
import config.ConfigReader;
import constants.FrameworkConstants;
import models.ProductInfo;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.pages.CartPage;
import pages.pages.HomePage;
import pages.pages.ProductDetailPage;
import pages.pages.SearchResultsPage;

import static utils.ScreenshotUtil.captureScreenshot;

/**
 * E-Commerce Product Purchase Flow Test
 * Validates complete purchase workflow from search to cart verification
 */
public class ProductPurchaseTest extends BaseTest {

    @Test(description = "Validate end-to-end product purchase flow with quantity and price verification",
            priority = 1)
    public void testProductPurchaseFlow() {

        int quantity = ConfigReader.getProductQuantity();
        int productIndex = 0;

        // Navigate to application
        HomePage homePage = new HomePage();
        homePage.navigateToHomePage(ConfigReader.getApplicationUrl());
        Assert.assertTrue(homePage.isHomePageLoaded(), "Home page failed to load");
        captureScreenshot("end-to-end product purchase flow", "Homepage displays");

        // Search and retrieve product information
        SearchResultsPage searchPage = homePage.performSearch(ConfigReader.getSearchKeyword());
        Assert.assertTrue(searchPage.areSearchResultsDisplayed(), "Search returned no results");
        captureScreenshot("end-to-end product purchase flow", "Search Result");

        ProductInfo product = searchPage.getProductInfoByIndex(productIndex);
        logInfo("Selected Product: " + product.getName() + " | Price: " + product.getPrice());

        // Navigate to product detail and verify product data
        ProductDetailPage productPage = searchPage.clickProductByIndex(productIndex);
        Assert.assertTrue(productPage.isProductDetailPageLoaded(), "Product detail page failed to load");
        Assert.assertEquals(productPage.getProductName(), product.getName(), "Product name mismatch");
        Assert.assertEquals(productPage.getProductPrice(), product.getPrice(), "Product price mismatch");
        captureScreenshot("end-to-end product purchase flow", "Product Detail Page");

        // Add product to cart and verify confirmation
        productPage.addToCartWithQuantity(quantity);
        Assert.assertTrue(productPage.isSuccessMessageDisplayed(), "Add to cart confirmation not displayed");
        Assert.assertTrue(productPage.getSuccessMessageText().contains(FrameworkConstants.SUCCESS_MESSAGE),
                "Invalid success message");
        Assert.assertEquals(homePage.getCartAmount(), quantity, "Cart badge count mismatch after adding");
        captureScreenshot("end-to-end product purchase flow", "Product added to the Cart");

        // Navigate to cart and verify contents
        CartPage cartPage = productPage.navigateToCart(ConfigReader.getApplicationUrl());
        Assert.assertTrue(cartPage.isCartPageLoaded(), "Cart page failed to load");
        Assert.assertTrue(cartPage.cartContainsItems(quantity), "Cart is empty");

        // Validate cart data
        Assert.assertEquals(cartPage.getFirstItemQuantity(), quantity, "Cart quantity mismatch");
        Assert.assertEquals(cartPage.getProductName(), product.getName(), "Cart product name mismatch");
        Assert.assertEquals(homePage.getCartAmount(), quantity, "Cart badge count mismatch in cart page");
        captureScreenshot("end-to-end product purchase flow", "Cart Page displays");

        // Verify pricing calculation
        String expectedTotal = product.calculateTotalPrice(quantity);
        String actualTotal = cartPage.getTotalPrice();
        Assert.assertEquals(actualTotal, expectedTotal,
                String.format("Total price mismatch | Expected: %s | Actual: %s", expectedTotal, actualTotal));

        logPass("Product purchase flow validated successfully");
    }
}