package com.pages;

import com.utils.JavaScriptUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.base.BasePage;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {
    private final By addToCartBtn = By.id("add-to-cart-button-pill");
    private final By addToCartBtnQuantity = By.id("shoppingCartQuantity");
    private final By cartAmount = By.cssSelector(".shoppingCart #iconShoppingDesktop");
    private final By positiveToastMsgContainer = By.id("positive-notification");
    private final By negativeToastMsgContainer = By.id("negative-notification");
    private final By cautionToastMsgContainer = By.id("caution-notification");
    private final By positiveToastMsg = By.cssSelector("#positive-notification .inline-message-toast__text");
    private final By negativeToastMsg = By.cssSelector("#negative-notification .inline-message-toast__text");
    private final By cautionToastMsg = By.cssSelector("#caution-notification .inline-message-toast__text");
    private final By positiveToastMsgProductName = By.cssSelector("#positive-notification .inline-message-toast__title");
    private final By negativeToastMsgProductName = By.cssSelector("#negative-notification .inline-message-toast__title");
    private final By cautionToastMsgProductName = By.cssSelector("#caution-notification .inline-message-toast__title");
    private final By productName = By.cssSelector(".itemName");
    private final By plusIcon = By.cssSelector(".minus-plus-icon.plus-icon");
    private final By minusIcon = By.cssSelector(".minus-plus-icon.minus-icon");
    private final By stockLabel = By.cssSelector(".itemActionBlock .stock-message-wrapper .status__label");
    private final JavaScriptUtility js;

    public ProductPage(WebDriver driver) {
        super(driver);
        this.js = new JavaScriptUtility(driver);
    }

    public void addToCart() {
        element.click(addToCartBtn);
    }

    public int getCurrentCartAmount() {
        String text = element.getElementAttributeText(cartAmount);
        if (text == null || text.isEmpty() || text.equals("0")) {
            return 0;
        }
        return Integer.parseInt(text.trim());
    }

    public boolean verifyCartAmountUpdated(int expectedAmount) {
        return element.verifyAttributeToBe(cartAmount, "textContent", String.valueOf(expectedAmount));
    }

    public boolean verifyAddToCartBtnQuantityUpdated(int expectedAmount) {
        return element.verifyAttributeToBe(addToCartBtnQuantity, "value", String.valueOf(expectedAmount));
    }

    public boolean isPositiveToastMsgShown() {
        return isToastMsgValid(positiveToastMsgContainer, positiveToastMsgProductName, positiveToastMsg, " 已加到購物車");
    }

    public boolean isNegativeToastMsgShown() {
        return isToastMsgValid(negativeToastMsgContainer, negativeToastMsgProductName, negativeToastMsg, " 庫存不足");
    }

    public boolean isCautionToastMsgShown() {
        return isToastMsgValid(cautionToastMsgContainer, cautionToastMsgProductName, cautionToastMsg, " 已從購物車移除");
    }

    private boolean isToastMsgValid(By containerLoc, By titleLoc, By textLoc, String expectedSuffix) {
        try {
            if (!element.isElementVisible(containerLoc)) {
                return false;
            }

            String currentProdName = element.getText(productName).trim();

            String toastProdName = element.getTextAfterPresence(titleLoc).trim();
            if (!currentProdName.equals(toastProdName)) {
                return false;
            }

            String actualToastText = element.getTextAfterPresence(textLoc).trim();
            String expectedToastText = currentProdName + expectedSuffix;

            return actualToastText.equals(expectedToastText);

        } catch (WebDriverException e) {
            // 發生任何異常（如 ElementNotFound 或 Timeout），安全回傳 false
            return false;
        }
    }

    public void setProductQuantity(int value) {
        addToCart();
        element.setAndTab(addToCartBtnQuantity, String.valueOf(value));
    }

    public int getProductQuantity() {
        String curQuantity = element.getElementAttributeText(addToCartBtnQuantity);
        if (curQuantity.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(curQuantity);
    }

    public boolean isAddToCartBtnQuantityReset() {
        return getProductQuantity() == 0;
    }

    public boolean isAddToCartBtnCounterIconHidden() {
        return !element.isElementVisible(plusIcon) && !element.isElementVisible(minusIcon);
    }

    public void clearCart() {
        js.clearShoppingCart();
    }

    public int getStockQuantity() {
        // 1. 確保元素存在並拿到裡面的原始文字
        String rawText = element.getTextAfterPresence(stockLabel);

        // 2. 使用正則表達式尋找數字。\\d+ 代表尋找連續的數字
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("\\d+");
        java.util.regex.Matcher matcher = pattern.matcher(rawText);

        // 3. 如果找到了，就轉換成 int 回傳
        if (matcher.find()) {
            return Integer.parseInt(matcher.group()); // 這裏會精準拿到 "29" 並變成 29
        }

        // 如果完全沒找到數字（例如網頁顯示：暫無存貨），安全回傳 0
        return 0;
    }

    public void clickAddIcon() {
        try {
            element.click(plusIcon);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void clickMinusIcon() {
        try {
            element.click(minusIcon);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
