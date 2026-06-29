package com.components;

import org.openqa.selenium.By;
import com.utils.ElementActions;

public class SearchBar {
    private final ElementActions element;

    private final By searchField = By.id("header_searcher_desktop_input");

    public SearchBar(ElementActions element) {
        this.element = element;
    }

    public String getSearchBarInputText() {
        return element.getElementAttributeText(searchField);
    }

    public void clearAndTypeSearchKeyword(String keyword) {
        element.setAndEnter(searchField, keyword);
    }
}