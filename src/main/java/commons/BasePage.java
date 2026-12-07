package commons;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageui.CommonPageUI;

import java.time.Duration;
import java.util.List;
import java.util.Set;

/**
 * Các hàm dùng chung cho lớp page object: thao tác browser, element, wait, JavaScript.
 */
public class BasePage {
    private final long longTimeout = GlobalConstants.LONG_TIMEOUT;
    private final long shortTimeout = GlobalConstants.SHORT_TIMEOUT;

    public void openUrl(WebDriver driver, String url) {
        driver.get(url);
    }

    public String getPageTitle(WebDriver driver) {
        return driver.getTitle();
    }

    public String getPageUrl(WebDriver driver) {
        return driver.getCurrentUrl();
    }

    public String getPageSource(WebDriver driver) {
        return driver.getPageSource();
    }

    public void backToPage(WebDriver driver) {
        driver.navigate().back();
    }

    public void refreshCurrentPage(WebDriver driver) {
        driver.navigate().refresh();
    }

    public void forwardToPage(WebDriver driver) {
        driver.navigate().forward();
    }

    public void acceptToAlert(WebDriver driver) {
        waitForAlertPresence(driver).accept();
    }

    public void cancelToAlert(WebDriver driver) {
        waitForAlertPresence(driver).dismiss();
    }

    public String getAlertText(WebDriver driver) {
        return waitForAlertPresence(driver).getText();
    }

    public void sendKeyToAlert(WebDriver driver, String textToSend) {
        waitForAlertPresence(driver).sendKeys(textToSend);
    }

    /**
     * Chuyển sang window/tab còn lại. Chỉ dùng khi có đúng 2 window/tab.
     *
     * @param windowID id của window đang đứng, lấy bằng {@code driver.getWindowHandle()}
     */
    public void switchToWindowById(WebDriver driver, String windowID) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs) {
            if (!id.equals(windowID)) {
                driver.switchTo().window(id);
                break;
            }
        }
    }

    /**
     * Chuyển sang window/tab có title đúng bằng expectedTitle. Dùng được với 2 window/tab trở lên.
     */
    public void switchToWindowByTitle(WebDriver driver, String expectedTitle) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs) {
            driver.switchTo().window(id);
            String actualTitle = driver.getTitle();
            if (actualTitle.equals(expectedTitle)) {
                break;
            }
        }
    }

    /**
     * Đóng hết các window/tab, trừ window/tab có id expectedID.
     */
    public void closeAllWindowWithoutExpectedID(WebDriver driver, String expectedID) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs) {
            if (!id.equals(expectedID)) {
                driver.switchTo().window(id);
                driver.close();
            }
        }
    }

    public Set<String> getAllWindowIDs(WebDriver driver) {
        return driver.getWindowHandles();
    }

    /**
     * Chờ có thêm 1 window/tab mới so với windowIDsBefore rồi chuyển sang window/tab mới đó.
     *
     * @param windowIDsBefore danh sách id window lấy bằng {@link #getAllWindowIDs(WebDriver)} trước thao tác mở tab mới
     */
    public void switchToNewWindow(WebDriver driver, Set<String> windowIDsBefore) {
        getWait(driver).until(ExpectedConditions.numberOfWindowsToBe(windowIDsBefore.size() + 1));
        for (String id : driver.getWindowHandles()) {
            if (!windowIDsBefore.contains(id)) {
                driver.switchTo().window(id);
                return;
            }
        }
    }

    public String getDynamicLocator(String locator, String... restParams) {
        return String.format(locator, (Object[]) restParams);
    }

    public Set<Cookie> getBrowserCookies(WebDriver driver) {
        return driver.manage().getCookies();
    }

    public void setCookies(WebDriver driver, Set<Cookie> cookies) {
        for (Cookie cookie : cookies) {
            driver.manage().addCookie(cookie);
        }
    }

    public void deleteCookies(WebDriver driver) {
        driver.manage().deleteAllCookies();
    }

    /**
     * Đổi locator dạng "tiền tố=giá trị" sang {@link By}. Tiền tố không phân biệt hoa thường:
     * xpath=, css=, id=, name=, class=, tagname=.
     */
    public By getByLocator(String locatorValue) {
        int separatorIndex = locatorValue.indexOf('=');
        if (separatorIndex < 0) {
            throw new IllegalArgumentException("Locator has no type prefix: " + locatorValue);
        }
        String type = locatorValue.substring(0, separatorIndex).toLowerCase();
        String value = locatorValue.substring(separatorIndex + 1);
        switch (type) {
            case "xpath":
                return By.xpath(value);
            case "css":
                return By.cssSelector(value);
            case "id":
                return By.id(value);
            case "name":
                return By.name(value);
            case "class":
                return By.className(value);
            case "tagname":
                return By.tagName(value);
            default:
                throw new IllegalArgumentException("Locator type is not supported: " + locatorValue);
        }
    }

    public WebElement getElement(WebDriver driver, String locator) {
        return driver.findElement(getByLocator(locator));
    }

    public List<WebElement> getListElement(WebDriver driver, String locator) {
        return driver.findElements(getByLocator(locator));
    }

    public List<WebElement> getListElement(WebDriver driver, String locator, String... restParams) {
        return driver.findElements(getByLocator(getDynamicLocator(locator, restParams)));
    }

    public void clickToElement(WebDriver driver, String locator) {
        getElement(driver, locator).click();
    }

    public void clickToElement(WebDriver driver, String locator, String... restParams) {
        getElement(driver, getDynamicLocator(locator, restParams)).click();
    }

    public void clickToElement(WebDriver driver, WebElement element) {
        element.click();
    }

    public void sendKeyToElement(WebDriver driver, String locator, String valueToSend) {
        getElement(driver, locator).clear();
        getElement(driver, locator).sendKeys(valueToSend);
    }

    public void sendKeyToElement(WebDriver driver, String locator, String valueToSend, String... restParams) {
        getElement(driver, getDynamicLocator(locator, restParams)).clear();
        getElement(driver, getDynamicLocator(locator, restParams)).sendKeys(valueToSend);
    }

    public void selectDropdown(WebDriver driver, String locator, String itemText) {
        new Select(getElement(driver, locator)).selectByVisibleText(itemText);
    }

    public void selectDropdown(WebDriver driver, String locator, String itemText, String... restParams) {
        new Select(getElement(driver, getDynamicLocator(locator, restParams))).selectByVisibleText(itemText);
    }

    public String getFirstSelectedOptionText(WebDriver driver, String locator) {
        return new Select(getElement(driver, locator)).getFirstSelectedOption().getText();
    }

    public boolean isDropdownMultiple(WebDriver driver, String locator) {
        return new Select(getElement(driver, locator)).isMultiple();
    }

    public void selectItemInCustomDropdown(WebDriver driver, String xpathParent, String xpathChild, String expectedText) {
        getElement(driver, xpathParent).click();
        clickToItemByText(driver, xpathChild, expectedText);
    }

    public void selectItemInCustomDropdownByHover(WebDriver driver, String xpathParent, String xpathChild, String expectedText) {
        hoverToElement(driver, xpathParent);
        clickToItemByText(driver, xpathChild, expectedText);
    }

    private void clickToItemByText(WebDriver driver, String xpathChild, String expectedText) {
        List<WebElement> allItems = getWait(driver)
                .until(ExpectedConditions.presenceOfAllElementsLocatedBy(getByLocator(xpathChild)));
        for (WebElement item : allItems) {
            if (item.getText().equals(expectedText)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoViewIfNeeded(true);", item);
                getWait(driver).until(ExpectedConditions.elementToBeClickable(item)).click();
                break;
            }
        }
    }

    public String getElementText(WebDriver driver, String locator) {
        return getElement(driver, locator).getText();
    }

    public String getElementText(WebDriver driver, String locator, String... restParams) {
        return getElement(driver, getDynamicLocator(locator, restParams)).getText();
    }

    public String getElementAttribute(WebDriver driver, String locator, String attributeName) {
        return getElement(driver, locator).getAttribute(attributeName);
    }

    public String getElementAttribute(WebDriver driver, String locator, String attributeName, String... restParams) {
        return getElement(driver, getDynamicLocator(locator, restParams)).getAttribute(attributeName);
    }

    public String getElementCssValue(WebDriver driver, String locator, String propertyName) {
        return getElement(driver, locator).getCssValue(propertyName);
    }

    public String getHexColorByRGBA(String rgbaColor) {
        return Color.fromString(rgbaColor).asHex().toUpperCase();
    }

    public int getListElementSize(WebDriver driver, String locator) {
        return getListElement(driver, locator).size();
    }

    public int getListElementSize(WebDriver driver, String locator, String... restParams) {
        return getListElement(driver, getDynamicLocator(locator, restParams)).size();
    }

    public void checkToCheckboxOrRadio(WebDriver driver, String locator) {
        if (!isElementSelected(driver, locator)) {
            clickToElement(driver, locator);
        }
    }

    public void checkToCheckboxOrRadio(WebDriver driver, String locator, String... restParams) {
        if (!isElementSelected(driver, getDynamicLocator(locator, restParams))) {
            clickToElement(driver, getDynamicLocator(locator, restParams));
        }
    }

    public void uncheckToCheckbox(WebDriver driver, String locator) {
        if (isElementSelected(driver, locator)) {
            clickToElement(driver, locator);
        }
    }

    public void uncheckToCheckbox(WebDriver driver, String locator, String... restParams) {
        if (isElementSelected(driver, getDynamicLocator(locator, restParams))) {
            clickToElement(driver, getDynamicLocator(locator, restParams));
        }
    }

    public boolean isElementDisplayed(WebDriver driver, String locator) {
        return getElement(driver, locator).isDisplayed();
    }

    public boolean isElementDisplayed(WebDriver driver, String locator, String... restParams) {
        return getElement(driver, getDynamicLocator(locator, restParams)).isDisplayed();
    }

    /**
     * Kiểm tra ngay (không chờ): trả về true nếu element không có trong DOM, hoặc có trong DOM nhưng bị ẩn.
     */
    public boolean isElementUndisplayed(WebDriver driver, String locator) {
        List<WebElement> elements = getListElement(driver, locator);
        return elements.isEmpty() || !elements.get(0).isDisplayed();
    }

    public boolean isElementUndisplayed(WebDriver driver, String locator, String... restParams) {
        return isElementUndisplayed(driver, getDynamicLocator(locator, restParams));
    }

    /**
     * Chờ tối đa timeoutInSecond để element hiển thị. Hết thời gian mà chưa hiển thị thì trả về false, không ném lỗi.
     * Dùng cho element có thể có hoặc không (popup quảng cáo, banner...).
     */
    public boolean isElementDisplayedWithin(WebDriver driver, String locator, long timeoutInSecond) {
        try {
            getWait(driver, timeoutInSecond).until(ExpectedConditions.visibilityOfElementLocated(getByLocator(locator)));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Đóng popup chung của site nếu nó hiện ra trong {@link GlobalConstants#SHORT_TIMEOUT} giây.
     */
    protected void closePopupIfDisplayed(WebDriver driver) {
        if (isElementDisplayedWithin(driver, CommonPageUI.POPUP_CLOSE_BUTTON, shortTimeout)) {
            waitForElementClickable(driver, CommonPageUI.POPUP_CLOSE_BUTTON);
            clickToElement(driver, CommonPageUI.POPUP_CLOSE_BUTTON);
            waitForElementInvisible(driver, CommonPageUI.POPUP_CLOSE_BUTTON);
        }
    }

    public boolean isElementSelected(WebDriver driver, String locator) {
        return getElement(driver, locator).isSelected();
    }

    public boolean isElementEnabled(WebDriver driver, String locator) {
        return getElement(driver, locator).isEnabled();
    }

    /**
     * Chờ iframe sẵn sàng rồi chuyển vào iframe đó.
     */
    public void switchToFrame(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(getByLocator(locator)));
    }

    public void switchToDefaultContent(WebDriver driver) {
        driver.switchTo().defaultContent();
    }

    public void hoverToElement(WebDriver driver, String locator) {
        new Actions(driver).moveToElement(getElement(driver, locator)).perform();
    }

    public void hoverToElement(WebDriver driver, String locator, String... restParams) {
        new Actions(driver).moveToElement(getElement(driver, getDynamicLocator(locator, restParams))).perform();
    }

    public void doubleClickToElement(WebDriver driver, String locator) {
        new Actions(driver).doubleClick(getElement(driver, locator)).perform();
    }

    public void rightClickToElement(WebDriver driver, String locator) {
        new Actions(driver).contextClick(getElement(driver, locator)).perform();
    }

    public void dragAndDropToElement(WebDriver driver, String sourceXpath, String targetXpath) {
        new Actions(driver).dragAndDrop(getElement(driver, sourceXpath), getElement(driver, targetXpath)).perform();
    }

    public void sendKeyboardToElement(WebDriver driver, String locator, Keys key) {
        new Actions(driver).sendKeys(getElement(driver, locator), key).perform();
    }

    public void pressEnterKey(WebDriver driver) {
        new Actions(driver).keyDown(Keys.ENTER).perform();
    }

    public void pressTabKey(WebDriver driver) {
        new Actions(driver).keyDown(Keys.TAB).perform();
    }

    public Object executeForBrowser(WebDriver driver, String javaScript) {
        return ((JavascriptExecutor) driver).executeScript(javaScript);
    }

    public String getInnerText(WebDriver driver) {
        return (String) ((JavascriptExecutor) driver).executeScript("return document.documentElement.innerText;");
    }

    public boolean isExpectedTextInInnerText(WebDriver driver, String expectedText) {
        String actualText = (String) ((JavascriptExecutor) driver)
                .executeScript("return document.documentElement.innerText.match('" + expectedText + "')[0];");
        return actualText.equals(expectedText);
    }

    public void scrollToBottomPage(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
    }

    public void navigateToUrlByJS(WebDriver driver, String url) {
        ((JavascriptExecutor) driver).executeScript("window.location = '" + url + "'");
        waitForPageLoaded(driver);
    }

    public void clickToElementByJS(WebDriver driver, String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", getElement(driver, locator));
    }

    public void clickToElementByJS(WebDriver driver, String locator, String... restParams) {
        clickToElementByJS(driver, getDynamicLocator(locator, restParams));
    }

    public void scrollToElementOnTop(WebDriver driver, String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getElement(driver, locator));
    }

    public void scrollToElementOnDown(WebDriver driver, String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", getElement(driver, locator));
    }

    public void setAttributeInDOM(WebDriver driver, String locator, String attributeName, String attributeValue) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].setAttribute('" + attributeName + "', '" + attributeValue + "');", getElement(driver, locator));
    }

    public void removeAttributeInDOM(WebDriver driver, String locator, String attributeRemove) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('" + attributeRemove + "');", getElement(driver, locator));
    }

    public void sendKeyToElementByJS(WebDriver driver, String locator, String value) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].setAttribute('value', '" + value + "')", getElement(driver, locator));
    }

    public String getAttributeInDOM(WebDriver driver, String locator, String attributeName) {
        return (String) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].getAttribute('" + attributeName + "');", getElement(driver, locator));
    }

    public String getElementValidationMessage(WebDriver driver, String locator) {
        return (String) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validationMessage;", getElement(driver, locator));
    }

    public boolean isImageLoaded(WebDriver driver, String locator) {
        return (boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].complete && typeof arguments[0]."
                + "naturalWidth != 'undefined' && arguments[0].naturalWidth > 0", getElement(driver, locator));
    }

    public boolean isPageLoadedSuccess(WebDriver driver) {
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        ExpectedCondition<Boolean> jQueryLoad = webDriver ->
                (Boolean) jsExecutor.executeScript("return (window.jQuery == null) || (jQuery.active === 0);");
        ExpectedCondition<Boolean> jsLoad = webDriver ->
                jsExecutor.executeScript("return document.readyState").toString().equals("complete");
        WebDriverWait explicitWait = getWait(driver);
        return explicitWait.until(jQueryLoad) && explicitWait.until(jsLoad);
    }

    /**
     * Chờ trang tải xong (document.readyState = complete và jQuery không còn request nào).
     */
    public void waitForPageLoaded(WebDriver driver) {
        isPageLoadedSuccess(driver);
    }

    public void waitForElementVisible(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.visibilityOfElementLocated(getByLocator(locator)));
    }

    public void waitForElementVisible(WebDriver driver, String locator, String... restParams) {
        waitForElementVisible(driver, getDynamicLocator(locator, restParams));
    }

    public void waitForElementPresence(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.presenceOfElementLocated(getByLocator(locator)));
    }

    public void waitForListElementVisible(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.visibilityOfAllElementsLocatedBy(getByLocator(locator)));
    }

    public void waitForListElementVisible(WebDriver driver, String locator, String... restParams) {
        waitForListElementVisible(driver, getDynamicLocator(locator, restParams));
    }

    public void waitForElementClickable(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.elementToBeClickable(getByLocator(locator)));
    }

    public void waitForElementClickable(WebDriver driver, String locator, String... restParams) {
        waitForElementClickable(driver, getDynamicLocator(locator, restParams));
    }

    public void waitForElementClickable(WebDriver driver, WebElement element) {
        getWait(driver).until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForElementInvisible(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(locator)));
    }

    public Alert waitForAlertPresence(WebDriver driver) {
        return getWait(driver).until(ExpectedConditions.alertIsPresent());
    }

    /**
     * Chờ tới khi condition trả về true, kiểm tra lại sau mỗi pollingInSecond giây.
     * Dùng cho việc cần thao tác lại mỗi lần kiểm tra, ví dụ bấm refresh hộp thư tới khi có mail.
     */
    public void waitForCondition(WebDriver driver, ExpectedCondition<Boolean> condition, long timeoutInSecond,
                                 long pollingInSecond) {
        getWait(driver, timeoutInSecond).pollingEvery(Duration.ofSeconds(pollingInSecond)).until(condition);
    }

    private WebDriverWait getWait(WebDriver driver) {
        return getWait(driver, longTimeout);
    }

    private WebDriverWait getWait(WebDriver driver, long timeoutInSecond) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSecond));
    }
}
