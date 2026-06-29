package com.pages;

import com.base.BasePage;
import com.components.SearchBar;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchResultPage extends BasePage {
    private final SearchBar searchBar;
    private final By noSearchResultTextSelector = By.cssSelector("#search-algolia-component > .w-100.d-flex.flex-wrap");
    private final By searchResultContainer = By.id("search-algolia-main");

    public SearchResultPage(WebDriver driver) {
        super(driver);
        this.searchBar = new SearchBar(this.element);
        element.waitForUrlToContain("search");
    }

    public boolean isRedirectToSearchResultPage() {
        return element.waitForUrlToContain("search") && element.isElementVisible(searchResultContainer);
    }

    public String getNoSearchResultText() {
        return element.getText(noSearchResultTextSelector);
    }

    public String getSearchBarInputText() {
        return searchBar.getSearchBarInputText();
    }
}
