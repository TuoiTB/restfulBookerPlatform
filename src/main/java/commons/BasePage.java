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

import java.time.Duration;
import java.util.List;
import java.util.Set;

/**
 * Các hàm dùng chung cho lớp page object và component: thao tác browser, element, wait, JavaScript.
 * Mọi hàm là protected: chỉ class con (page object, component) gọi được, test không gọi thẳng được.
 * Việc chuẩn bị trạng thái cho test (xoá cookie, mở URL) dùng hàm của {@link BaseTest}.
 */
public abstract class BasePage {
    private final long longTimeout = GlobalConstants.LONG_TIMEOUT;
    private final long shortTimeout = GlobalConstants.SHORT_TIMEOUT;

    protected void openUrl(WebDriver driver, String url) {
        driver.get(url);
    }

    protected String getPageTitle(WebDriver driver) {
        return driver.getTitle();
    }

    protected String getPageUrl(WebDriver driver) {
        return driver.getCurrentUrl();
    }

    protected String getPageSource(WebDriver driver) {
        return driver.getPageSource();
    }

    protected void backToPage(WebDriver driver) {
        driver.navigate().back();
    }

    protected void refreshCurrentPage(WebDriver driver) {
        driver.navigate().refresh();
    }

    protected void forwardToPage(WebDriver driver) {
        driver.navigate().forward();
    }

    protected void acceptToAlert(WebDriver driver) {
        waitForAlertPresence(driver).accept();
    }

    protected void cancelToAlert(WebDriver driver) {
        waitForAlertPresence(driver).dismiss();
    }

    protected String getAlertText(WebDriver driver) {
        return waitForAlertPresence(driver).getText();
    }

    protected void sendKeyToAlert(WebDriver driver, String textToSend) {
        waitForAlertPresence(driver).sendKeys(textToSend);
    }

    /**
     * Chuyển sang window/tab còn lại. Chỉ dùng khi có đúng 2 window/tab.
     *
     * @param windowID id của window đang đứng, lấy bằng {@code driver.getWindowHandle()}
     */
    protected void switchToWindowById(WebDriver driver, String windowID) {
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
    protected void switchToWindowByTitle(WebDriver driver, String expectedTitle) {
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
    protected void closeAllWindowWithoutExpectedID(WebDriver driver, String expectedID) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs) {
            if (!id.equals(expectedID)) {
                driver.switchTo().window(id);
                driver.close();
            }
        }
    }

    protected Set<String> getAllWindowIDs(WebDriver driver) {
        return driver.getWindowHandles();
    }

    /**
     * Chờ có thêm 1 window/tab mới so với windowIDsBefore rồi chuyển sang window/tab mới đó.
     *
     * @param windowIDsBefore danh sách id window lấy bằng {@link #getAllWindowIDs(WebDriver)} trước thao tác mở tab mới
     */
    protected void switchToNewWindow(WebDriver driver, Set<String> windowIDsBefore) {
        getWait(driver).until(ExpectedConditions.numberOfWindowsToBe(windowIDsBefore.size() + 1));
        for (String id : driver.getWindowHandles()) {
            if (!windowIDsBefore.contains(id)) {
                driver.switchTo().window(id);
                return;
            }
        }
    }

    protected String getDynamicLocator(String locator, String... restParams) {
        return String.format(locator, (Object[]) restParams);
    }

    protected Set<Cookie> getBrowserCookies(WebDriver driver) {
        return driver.manage().getCookies();
    }

    protected void setCookies(WebDriver driver, Set<Cookie> cookies) {
        for (Cookie cookie : cookies) {
            driver.manage().addCookie(cookie);
        }
    }

    protected void deleteCookies(WebDriver driver) {
        driver.manage().deleteAllCookies();
    }

    /**
     * Đổi locator dạng "tiền tố=giá trị" sang {@link By}. Tiền tố không phân biệt hoa thường:
     * xpath=, css=, id=, name=, class=, tagname=.
     */
    protected By getByLocator(String locatorValue) {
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

    protected WebElement getElement(WebDriver driver, String locator) {
        return driver.findElement(getByLocator(locator));
    }

    protected List<WebElement> getListElement(WebDriver driver, String locator) {
        return driver.findElements(getByLocator(locator));
    }

    protected List<WebElement> getListElement(WebDriver driver, String locator, String... restParams) {
        return driver.findElements(getByLocator(getDynamicLocator(locator, restParams)));
    }

    protected void clickToElement(WebDriver driver, String locator) {
        getElement(driver, locator).click();
    }

    protected void clickToElement(WebDriver driver, String locator, String... restParams) {
        getElement(driver, getDynamicLocator(locator, restParams)).click();
    }

    protected void clickToElement(WebDriver driver, WebElement element) {
        element.click();
    }

    protected void sendKeyToElement(WebDriver driver, String locator, String valueToSend) {
        getElement(driver, locator).clear();
        getElement(driver, locator).sendKeys(valueToSend);
    }

    protected void sendKeyToElement(WebDriver driver, String locator, String valueToSend, String... restParams) {
        getElement(driver, getDynamicLocator(locator, restParams)).clear();
        getElement(driver, getDynamicLocator(locator, restParams)).sendKeys(valueToSend);
    }

    protected void selectDropdown(WebDriver driver, String locator, String itemText) {
        new Select(getElement(driver, locator)).selectByVisibleText(itemText);
    }

    protected void selectDropdown(WebDriver driver, String locator, String itemText, String... restParams) {
        new Select(getElement(driver, getDynamicLocator(locator, restParams))).selectByVisibleText(itemText);
    }

    protected String getFirstSelectedOptionText(WebDriver driver, String locator) {
        return new Select(getElement(driver, locator)).getFirstSelectedOption().getText();
    }

    protected boolean isDropdownMultiple(WebDriver driver, String locator) {
        return new Select(getElement(driver, locator)).isMultiple();
    }

    protected void selectItemInCustomDropdown(WebDriver driver, String xpathParent, String xpathChild, String expectedText) {
        getElement(driver, xpathParent).click();
        clickToItemByText(driver, xpathChild, expectedText);
    }

    protected void selectItemInCustomDropdownByHover(WebDriver driver, String xpathParent, String xpathChild, String expectedText) {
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

    protected String getElementText(WebDriver driver, String locator) {
        return getElement(driver, locator).getText();
    }

    protected String getElementText(WebDriver driver, String locator, String... restParams) {
        return getElement(driver, getDynamicLocator(locator, restParams)).getText();
    }

    protected String getElementAttribute(WebDriver driver, String locator, String attributeName) {
        return getElement(driver, locator).getAttribute(attributeName);
    }

    protected String getElementAttribute(WebDriver driver, String locator, String attributeName, String... restParams) {
        return getElement(driver, getDynamicLocator(locator, restParams)).getAttribute(attributeName);
    }

    protected String getElementCssValue(WebDriver driver, String locator, String propertyName) {
        return getElement(driver, locator).getCssValue(propertyName);
    }

    protected String getHexColorByRGBA(String rgbaColor) {
        return Color.fromString(rgbaColor).asHex().toUpperCase();
    }

    protected int getListElementSize(WebDriver driver, String locator) {
        return getListElement(driver, locator).size();
    }

    protected int getListElementSize(WebDriver driver, String locator, String... restParams) {
        return getListElement(driver, getDynamicLocator(locator, restParams)).size();
    }

    protected void checkToCheckboxOrRadio(WebDriver driver, String locator) {
        if (!isElementSelected(driver, locator)) {
            clickToElement(driver, locator);
        }
    }

    protected void checkToCheckboxOrRadio(WebDriver driver, String locator, String... restParams) {
        if (!isElementSelected(driver, getDynamicLocator(locator, restParams))) {
            clickToElement(driver, getDynamicLocator(locator, restParams));
        }
    }

    protected void uncheckToCheckbox(WebDriver driver, String locator) {
        if (isElementSelected(driver, locator)) {
            clickToElement(driver, locator);
        }
    }

    protected void uncheckToCheckbox(WebDriver driver, String locator, String... restParams) {
        if (isElementSelected(driver, getDynamicLocator(locator, restParams))) {
            clickToElement(driver, getDynamicLocator(locator, restParams));
        }
    }

    protected boolean isElementDisplayed(WebDriver driver, String locator) {
        return getElement(driver, locator).isDisplayed();
    }

    protected boolean isElementDisplayed(WebDriver driver, String locator, String... restParams) {
        return getElement(driver, getDynamicLocator(locator, restParams)).isDisplayed();
    }

    /**
     * Kiểm tra ngay (không chờ): trả về true nếu element không có trong DOM, hoặc có trong DOM nhưng bị ẩn.
     */
    protected boolean isElementUndisplayed(WebDriver driver, String locator) {
        List<WebElement> elements = getListElement(driver, locator);
        return elements.isEmpty() || !elements.get(0).isDisplayed();
    }

    protected boolean isElementUndisplayed(WebDriver driver, String locator, String... restParams) {
        return isElementUndisplayed(driver, getDynamicLocator(locator, restParams));
    }

    /**
     * Chờ tối đa timeoutInSecond để element hiển thị. Hết thời gian mà chưa hiển thị thì trả về false, không ném lỗi.
     * Dùng cho element có thể có hoặc không (popup quảng cáo, banner...).
     */
    protected boolean isElementDisplayedWithin(WebDriver driver, String locator, long timeoutInSecond) {
        try {
            getWait(driver, timeoutInSecond).until(ExpectedConditions.visibilityOfElementLocated(getByLocator(locator)));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean isElementSelected(WebDriver driver, String locator) {
        return getElement(driver, locator).isSelected();
    }

    protected boolean isElementEnabled(WebDriver driver, String locator) {
        return getElement(driver, locator).isEnabled();
    }

    /**
     * Chờ iframe sẵn sàng rồi chuyển vào iframe đó.
     */
    protected void switchToFrame(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(getByLocator(locator)));
    }

    protected void switchToDefaultContent(WebDriver driver) {
        driver.switchTo().defaultContent();
    }

    protected void hoverToElement(WebDriver driver, String locator) {
        new Actions(driver).moveToElement(getElement(driver, locator)).perform();
    }

    protected void hoverToElement(WebDriver driver, String locator, String... restParams) {
        new Actions(driver).moveToElement(getElement(driver, getDynamicLocator(locator, restParams))).perform();
    }

    protected void doubleClickToElement(WebDriver driver, String locator) {
        new Actions(driver).doubleClick(getElement(driver, locator)).perform();
    }

    protected void rightClickToElement(WebDriver driver, String locator) {
        new Actions(driver).contextClick(getElement(driver, locator)).perform();
    }

    protected void dragAndDropToElement(WebDriver driver, String sourceXpath, String targetXpath) {
        new Actions(driver).dragAndDrop(getElement(driver, sourceXpath), getElement(driver, targetXpath)).perform();
    }

    protected void sendKeyboardToElement(WebDriver driver, String locator, Keys key) {
        new Actions(driver).sendKeys(getElement(driver, locator), key).perform();
    }

    protected void pressEnterKey(WebDriver driver) {
        new Actions(driver).keyDown(Keys.ENTER).perform();
    }

    protected void pressTabKey(WebDriver driver) {
        new Actions(driver).keyDown(Keys.TAB).perform();
    }

    protected Object executeForBrowser(WebDriver driver, String javaScript) {
        return ((JavascriptExecutor) driver).executeScript(javaScript);
    }

    protected String getInnerText(WebDriver driver) {
        return (String) ((JavascriptExecutor) driver).executeScript("return document.documentElement.innerText;");
    }

    protected boolean isExpectedTextInInnerText(WebDriver driver, String expectedText) {
        String actualText = (String) ((JavascriptExecutor) driver)
                .executeScript("return document.documentElement.innerText.match('" + expectedText + "')[0];");
        return actualText.equals(expectedText);
    }

    protected void scrollToBottomPage(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
    }

    protected void navigateToUrlByJS(WebDriver driver, String url) {
        ((JavascriptExecutor) driver).executeScript("window.location = '" + url + "'");
        waitForPageLoaded(driver);
    }

    protected void clickToElementByJS(WebDriver driver, String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", getElement(driver, locator));
    }

    protected void clickToElementByJS(WebDriver driver, String locator, String... restParams) {
        clickToElementByJS(driver, getDynamicLocator(locator, restParams));
    }

    protected void scrollToElementOnTop(WebDriver driver, String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getElement(driver, locator));
    }

    /**
     * Cuộn tức thì (bỏ qua smooth scroll của trang) để element nằm giữa màn hình.
     * Dùng trước khi bấm element bị thanh nav dính (sticky) che.
     */
    protected void scrollToElementOnCenter(WebDriver driver, String locator) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", getElement(driver, locator));
    }

    protected void scrollToElementOnDown(WebDriver driver, String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", getElement(driver, locator));
    }

    protected void setAttributeInDOM(WebDriver driver, String locator, String attributeName, String attributeValue) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].setAttribute('" + attributeName + "', '" + attributeValue + "');", getElement(driver, locator));
    }

    protected void removeAttributeInDOM(WebDriver driver, String locator, String attributeRemove) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('" + attributeRemove + "');", getElement(driver, locator));
    }

    protected void sendKeyToElementByJS(WebDriver driver, String locator, String value) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].setAttribute('value', '" + value + "')", getElement(driver, locator));
    }

    protected String getAttributeInDOM(WebDriver driver, String locator, String attributeName) {
        return (String) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].getAttribute('" + attributeName + "');", getElement(driver, locator));
    }

    protected String getElementValidationMessage(WebDriver driver, String locator) {
        return (String) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validationMessage;", getElement(driver, locator));
    }

    protected boolean isImageLoaded(WebDriver driver, String locator) {
        return (boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].complete && typeof arguments[0]."
                + "naturalWidth != 'undefined' && arguments[0].naturalWidth > 0", getElement(driver, locator));
    }

    protected boolean isPageLoadedSuccess(WebDriver driver) {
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
    protected void waitForPageLoaded(WebDriver driver) {
        isPageLoadedSuccess(driver);
    }

    protected void waitForElementVisible(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.visibilityOfElementLocated(getByLocator(locator)));
    }

    protected void waitForElementVisible(WebDriver driver, String locator, String... restParams) {
        waitForElementVisible(driver, getDynamicLocator(locator, restParams));
    }

    protected void waitForElementPresence(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.presenceOfElementLocated(getByLocator(locator)));
    }

    protected void waitForListElementVisible(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.visibilityOfAllElementsLocatedBy(getByLocator(locator)));
    }

    protected void waitForListElementVisible(WebDriver driver, String locator, String... restParams) {
        waitForListElementVisible(driver, getDynamicLocator(locator, restParams));
    }

    protected void waitForElementClickable(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.elementToBeClickable(getByLocator(locator)));
    }

    protected void waitForElementClickable(WebDriver driver, String locator, String... restParams) {
        waitForElementClickable(driver, getDynamicLocator(locator, restParams));
    }

    protected void waitForElementClickable(WebDriver driver, WebElement element) {
        getWait(driver).until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void waitForElementInvisible(WebDriver driver, String locator) {
        getWait(driver).until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(locator)));
    }

    protected Alert waitForAlertPresence(WebDriver driver) {
        return getWait(driver).until(ExpectedConditions.alertIsPresent());
    }

    /**
     * Chờ tới khi condition trả về true, kiểm tra lại sau mỗi pollingInSecond giây.
     * Dùng cho việc cần thao tác lại mỗi lần kiểm tra, ví dụ bấm refresh hộp thư tới khi có mail.
     */
    protected void waitForCondition(WebDriver driver, ExpectedCondition<Boolean> condition, long timeoutInSecond,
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
