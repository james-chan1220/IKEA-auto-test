package com.pages;

import com.base.BasePage;
import com.components.SearchBar;

import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final SearchBar searchBar;

    public HomePage(WebDriver driver) {
        super(driver);
        this.searchBar = new SearchBar(this.element);
    }

    public SearchResultPage searchProductByEnter(String productName) {
        searchBar.clearAndTypeSearchKeyword(productName);
        SearchResultPage nextPage = new SearchResultPage(driver);

        // 💡 讓頁面自己檢查自己有沒有載入成功
        if (!nextPage.isRedirectToSearchResultPage()) {
            throw new IllegalStateException("無法成功載入搜尋結果頁！");
        }
        return nextPage;
    }
}
