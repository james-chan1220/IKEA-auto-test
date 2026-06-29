package com.tests;

import com.base.BaseTest;
import com.pages.SearchResultPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SearchProductTest extends BaseTest {
    /// 成功找到結果
    @Test
    public void testSearchProduct() {
        SearchResultPage searchResultPage = homePage.searchProductByEnter("床");
        Assert.assertTrue(searchResultPage.isRedirectToSearchResultPage(), "未能成功跳轉至搜尋頁面");
    }

    /// 找不到任何結果
    @Test
    public void testSearchProductNoResult() {
        SearchResultPage searchResultPage = homePage.searchProductByEnter("ASasdsadasda2d2e23");

        String searchResultText = searchResultPage.getNoSearchResultText();
        // Practically i18n key will be used here instead of hard coded text
        Assert.assertTrue(searchResultText.contains("找不到任何結果"), "實際文字為: " + searchResultText);
    }

    /// Should trim multiple space input into empty string input result
    @Test
    public void testSearchProductWithManySpaces() {
        SearchResultPage searchResultPage = homePage.searchProductByEnter("    ");
        String searchInput = searchResultPage.getSearchBarInputText();
        Assert.assertTrue(searchInput.contentEquals(""), "複數空白鍵輸入應該會變為空白輸入而非複數空白鍵input");
    }

    /// 包含不同數量空白輸入的data provider
    @DataProvider(name = "spaceTrimData")
    public Object[][] getSpaceTestData() {
        return new Object[][] {
            { "12  12", "12 12" },      // 狀況一：中間多空白
            { " 13 13", "13 13" },      // 狀況二：開頭有空白
            { "  14  14  ", "14 14" }   // 狀況三：開頭、中間、結尾都有多個空白
        };
    }

    /// Should trim extra spaces correctly
    @Test(dataProvider = "spaceTrimData")
    public void testSearchProductWithExtraSpacesBetweenWords(String input, String expected) {
        SearchResultPage searchResultPage = homePage.searchProductByEnter(input);
        String searchInput = searchResultPage.getSearchBarInputText();
        Assert.assertEquals(searchInput, expected, 
            String.format("當輸入為 '%s' 時，系統未能正確將其縮減為 '%s'", input, expected));
    }
}
