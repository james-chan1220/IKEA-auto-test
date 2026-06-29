package com.tests;

import com.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

import com.base.BaseTest;
import org.testng.annotations.Test;

public class ShoppingCartTest extends BaseTest {
    private ProductPage productPage;

    @BeforeMethod
    public void loadProductPage() {
        // product link may outdated, for demo only
        driver.get("https://www.ikea.com.hk/zh/products/clothes-and-shoes-organiser/hangers-and-acc-for-clothes-and-shoes/spruttig-art-40317078");
        productPage = new ProductPage(driver);
    }

    /// 成功將貨品加入購物車
    @Test
    public void testAddedToCartSuccessfully() {
        int curCartAmount = productPage.getCurrentCartAmount();
        productPage.addToCart();
        Assert.assertTrue(productPage.verifyCartAmountUpdated(curCartAmount + 1), "無法加入購物車");
    }

    /// 貨物加入購物車時，應顯示 Toast Message
    @Test
    public void testAddToCartShowsToastNotification() {
        productPage.addToCart();
        Assert.assertTrue(productPage.isPositiveToastMsgShown(), "Toast message 沒有顯示");
    }

    /// 貨物從購物車移除時，應顯示 Toast Message
    @Test
    public void testRemoveFromCartShowsToastNotification() {
        productPage.setProductQuantity(0);
        Assert.assertTrue(productPage.isCautionToastMsgShown(), "Toast message 沒有顯示");
    }

    /// 貨物數量超過庫存上限再時，應顯示 Toast Message
    @Test
    public void testLargerThanStockQuantityToastNotification() {
        productPage.setProductQuantity(9999999);
        productPage.clickAddIcon();
        Assert.assertTrue(productPage.isNegativeToastMsgShown(), "Toast message 沒有顯示");
    }

    /// 即使輸入invalid數量也能handle (reset to 0)
    @Test
    public void testInputInvalidQuantityToCart() {
        productPage.setProductQuantity(-1);
        Assert.assertTrue(productPage.isAddToCartBtnQuantityReset(), "貨品數量應該重置為0");
        Assert.assertTrue(productPage.isAddToCartBtnCounterIconHidden(), "貨品數量為0時不應該出現 +/- 按鈕");
    }

    /// 輸入0
    @Test
    public void testInputZeroQuantityToCart() {
        productPage.setProductQuantity(0);
        Assert.assertTrue(productPage.isAddToCartBtnQuantityReset(), "貨品數量應該重置為0");
        Assert.assertTrue(productPage.isAddToCartBtnCounterIconHidden(), "貨品數量為0時不應該出現 +/- 按鈕");
    }

    /// 輸入最大庫存量
    @Test
    public void testInputMaximumStockQuantity() {
        int curCartAmount = productPage.getCurrentCartAmount();
        int stockQuantity = productPage.getStockQuantity();
        productPage.setProductQuantity(stockQuantity);
        boolean isQuantityUpdated = productPage.verifyAddToCartBtnQuantityUpdated(stockQuantity);
        Assert.assertTrue(isQuantityUpdated, "貨品數量未能順利更改為最大庫存量");
        Assert.assertTrue(productPage.verifyCartAmountUpdated(stockQuantity + curCartAmount), "購物車貨品數量未能順利更改為最大庫存量");
    }

    /// 輸入最大庫存量後+1數量
    @Test
    public void testInputMaximumStockQuantityAndAddOne() {
        int curCartAmount = productPage.getCurrentCartAmount();
        int stockQuantity = productPage.getStockQuantity();
        productPage.setProductQuantity(stockQuantity);
        productPage.clickAddIcon();
        Assert.assertTrue(productPage.verifyAddToCartBtnQuantityUpdated(stockQuantity), "貨品數量不應該大於最大庫存量");
        Assert.assertTrue(productPage.verifyCartAmountUpdated(stockQuantity + curCartAmount), "購物車貨品數量未能順利更改為最大庫存量");
    }

    /// 輸入大於存貨量時應自動設置為最大存貨量
    @Test
    public void testInputAmountLargerThanStockQuantity() {
        int curCartAmount = productPage.getCurrentCartAmount();
        productPage.setProductQuantity(9999999);
        int stockQuantity = productPage.getStockQuantity();
        int productQuantity = productPage.getProductQuantity();
        Assert.assertEquals(stockQuantity, productQuantity, "應自動設置為最大存貨量");
        Assert.assertTrue(productPage.verifyCartAmountUpdated(curCartAmount + stockQuantity), "購物車貨品數量錯誤");
    }

    /// 測試add icon UI功能
    @Test
    public void testClickAddIcon() {
        int curCartAmount = productPage.getCurrentCartAmount();
        productPage.addToCart();
        productPage.clickAddIcon();
        boolean isQuantityUpdated = productPage.verifyAddToCartBtnQuantityUpdated(2);
        Assert.assertTrue(isQuantityUpdated, "貨品數量未能順利更改為2");
        Assert.assertTrue(productPage.verifyCartAmountUpdated(2 + curCartAmount), "無法加入購物車");
    }

    /// 測試minus icon UI功能
    @Test
    public void testClickMinusIcon() {
        int curCartAmount = productPage.getCurrentCartAmount();
        productPage.addToCart();
        productPage.clickMinusIcon();
        boolean isQuantityUpdated = productPage.verifyAddToCartBtnQuantityUpdated(0);
        Assert.assertTrue(isQuantityUpdated, "貨品數量未能順利更改為0");
        Assert.assertTrue(productPage.verifyCartAmountUpdated(curCartAmount), "無法清空購物車");
    }
}
