package commons;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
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
    protected final WebDriver driver;
    private final long longTimeout = GlobalConstants.LONG_TIMEOUT;
    private final long shortTimeout = GlobalConstants.SHORT_TIMEOUT;

    /**
     * Page object/component truyền driver lên đây một lần; mọi hàm bên dưới dùng driver này.
     */
    protected BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected void openUrl(String url) {
        driver.get(url);
    }

    protected String getPageTitle() {
        return driver.getTitle();
    }

    protected String getPageUrl() {
        return driver.getCurrentUrl();
    }

    protected String getPageSource() {
        return driver.getPageSource();
    }

    protected void backToPage() {
        driver.navigate().back();
    }

    protected void refreshCurrentPage() {
        driver.navigate().refresh();
    }

    protected void forwardToPage() {
        driver.navigate().forward();
    }

    protected void acceptToAlert() {
        waitForAlertPresence().accept();
    }

    protected void cancelToAlert() {
        waitForAlertPresence().dismiss();
    }

    protected String getAlertText() {
        return waitForAlertPresence().getText();
    }

    protected void sendKeyToAlert(String textToSend) {
        waitForAlertPresence().sendKeys(textToSend);
    }

    /**
     * Chuyển sang window/tab còn lại. Chỉ dùng khi có đúng 2 window/tab.
     *
     * @param windowID id của window đang đứng, lấy bằng {@code driver.getWindowHandle()}
     */
    protected void switchToWindowById(String windowID) {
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
    protected void switchToWindowByTitle(String expectedTitle) {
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
    protected void closeAllWindowWithoutExpectedID(String expectedID) {
        Set<String> allIDs = driver.getWindowHandles();
        for (String id : allIDs) {
            if (!id.equals(expectedID)) {
                driver.switchTo().window(id);
                driver.close();
            }
        }
    }

    protected Set<String> getAllWindowIDs() {
        return driver.getWindowHandles();
    }

    /**
     * Chờ có thêm 1 window/tab mới so với windowIDsBefore rồi chuyển sang window/tab mới đó.
     *
     * @param windowIDsBefore danh sách id window lấy bằng {@link #getAllWindowIDs()} trước thao tác mở tab mới
     */
    protected void switchToNewWindow(Set<String> windowIDsBefore) {
        getWait().until(ExpectedConditions.numberOfWindowsToBe(windowIDsBefore.size() + 1));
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

    protected Set<Cookie> getBrowserCookies() {
        return driver.manage().getCookies();
    }

    protected void setCookies(Set<Cookie> cookies) {
        for (Cookie cookie : cookies) {
            driver.manage().addCookie(cookie);
        }
    }

    protected void deleteCookies() {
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

    protected WebElement getElement(String locator) {
        return driver.findElement(getByLocator(locator));
    }

    protected List<WebElement> getListElement(String locator) {
        return driver.findElements(getByLocator(locator));
    }

    protected List<WebElement> getListElement(String locator, String... restParams) {
        return driver.findElements(getByLocator(getDynamicLocator(locator, restParams)));
    }

    protected void clickToElement(String locator) {
        getElement(locator).click();
    }

    protected void clickToElement(String locator, String... restParams) {
        getElement(getDynamicLocator(locator, restParams)).click();
    }

    protected void clickToElement(WebElement element) {
        element.click();
    }

    protected void sendKeyToElement(String locator, String valueToSend) {
        getElement(locator).clear();
        getElement(locator).sendKeys(valueToSend);
    }

    /**
     * Chọn hết chữ trong ô (Ctrl+A, trên macOS là Cmd+A) rồi gõ đè giá trị mới.
     * Dùng cho ô mà clear() không xoá được, ví dụ ô ngày của react-datepicker.
     */
    protected void replaceTextInElement(String locator, String valueToSend) {
        Keys selectAllModifier = System.getProperty("os.name").toLowerCase().contains("mac") ? Keys.COMMAND : Keys.CONTROL;
        getElement(locator).sendKeys(Keys.chord(selectAllModifier, "a"), valueToSend);
    }

    protected void sendKeyToElement(String locator, String valueToSend, String... restParams) {
        getElement(getDynamicLocator(locator, restParams)).clear();
        getElement(getDynamicLocator(locator, restParams)).sendKeys(valueToSend);
    }

    protected void selectDropdown(String locator, String itemText) {
        new Select(getElement(locator)).selectByVisibleText(itemText);
    }

    protected void selectDropdown(String locator, String itemText, String... restParams) {
        new Select(getElement(getDynamicLocator(locator, restParams))).selectByVisibleText(itemText);
    }

    protected String getFirstSelectedOptionText(String locator) {
        return new Select(getElement(locator)).getFirstSelectedOption().getText();
    }

    protected boolean isDropdownMultiple(String locator) {
        return new Select(getElement(locator)).isMultiple();
    }

    protected void selectItemInCustomDropdown(String xpathParent, String xpathChild, String expectedText) {
        getElement(xpathParent).click();
        clickToItemByText(xpathChild, expectedText);
    }

    protected void selectItemInCustomDropdownByHover(String xpathParent, String xpathChild, String expectedText) {
        hoverToElement(xpathParent);
        clickToItemByText(xpathChild, expectedText);
    }

    private void clickToItemByText(String xpathChild, String expectedText) {
        List<WebElement> allItems = getWait()
                .until(ExpectedConditions.presenceOfAllElementsLocatedBy(getByLocator(xpathChild)));
        for (WebElement item : allItems) {
            if (item.getText().equals(expectedText)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoViewIfNeeded(true);", item);
                getWait().until(ExpectedConditions.elementToBeClickable(item)).click();
                break;
            }
        }
    }

    protected String getElementText(String locator) {
        return getElement(locator).getText();
    }

    protected String getElementText(String locator, String... restParams) {
        return getElement(getDynamicLocator(locator, restParams)).getText();
    }

    protected String getElementAttribute(String locator, String attributeName) {
        return getElement(locator).getAttribute(attributeName);
    }

    protected String getElementAttribute(String locator, String attributeName, String... restParams) {
        return getElement(getDynamicLocator(locator, restParams)).getAttribute(attributeName);
    }

    protected String getElementCssValue(String locator, String propertyName) {
        return getElement(locator).getCssValue(propertyName);
    }

    protected String getHexColorByRGBA(String rgbaColor) {
        return Color.fromString(rgbaColor).asHex().toUpperCase();
    }

    protected int getListElementSize(String locator) {
        return getListElement(locator).size();
    }

    protected int getListElementSize(String locator, String... restParams) {
        return getListElement(getDynamicLocator(locator, restParams)).size();
    }

    protected void checkToCheckboxOrRadio(String locator) {
        if (!isElementSelected(locator)) {
            clickToElement(locator);
        }
    }

    protected void checkToCheckboxOrRadio(String locator, String... restParams) {
        if (!isElementSelected(getDynamicLocator(locator, restParams))) {
            clickToElement(getDynamicLocator(locator, restParams));
        }
    }

    protected void uncheckToCheckbox(String locator) {
        if (isElementSelected(locator)) {
            clickToElement(locator);
        }
    }

    protected void uncheckToCheckbox(String locator, String... restParams) {
        if (isElementSelected(getDynamicLocator(locator, restParams))) {
            clickToElement(getDynamicLocator(locator, restParams));
        }
    }

    protected boolean isElementDisplayed(String locator) {
        return getElement(locator).isDisplayed();
    }

    protected boolean isElementDisplayed(String locator, String... restParams) {
        return getElement(getDynamicLocator(locator, restParams)).isDisplayed();
    }

    /**
     * Kiểm tra ngay (không chờ): trả về true nếu element không có trong DOM, hoặc có trong DOM nhưng bị ẩn.
     */
    protected boolean isElementUndisplayed(String locator) {
        List<WebElement> elements = getListElement(locator);
        return elements.isEmpty() || !elements.get(0).isDisplayed();
    }

    protected boolean isElementUndisplayed(String locator, String... restParams) {
        return isElementUndisplayed(getDynamicLocator(locator, restParams));
    }

    /**
     * Chờ tối đa timeoutInSecond để element hiển thị. Hết thời gian mà chưa hiển thị thì trả về false, không ném lỗi.
     * Dùng cho element có thể có hoặc không (popup quảng cáo, banner...).
     */
    /**
     * Chờ tối đa timeoutInSecond để element biến mất (không còn trong DOM hoặc bị ẩn). Biến mất thì trả về true,
     * hết thời gian mà vẫn còn hiển thị thì trả về false, không ném lỗi.
     * Dùng khi trang cập nhật bất đồng bộ và không có tín hiệu nào báo đã cập nhật xong.
     */
    protected boolean isElementUndisplayedWithin(String locator, long timeoutInSecond, String... restParams) {
        try {
            getWait(timeoutInSecond).until(ExpectedConditions.invisibilityOfElementLocated(
                    getByLocator(getDynamicLocator(locator, restParams))));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean isElementDisplayedWithin(String locator, long timeoutInSecond, String... restParams) {
        try {
            getWait(timeoutInSecond).ignoring(StaleElementReferenceException.class).until(
                    ExpectedConditions.visibilityOfElementLocated(getByLocator(getDynamicLocator(locator, restParams))));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Chờ tối đa {@link GlobalConstants#LONG_TIMEOUT} giây để element hiển thị: hiện thì true, hết giờ thì false.
     * Chỉ một lần chờ, không tìm lại element lần hai, nên không lỗi khi trang render lại giữa chừng.
     * Dùng cho các hàm isXxxDisplayed của page object (hết giờ thì verifyTrue ghi lỗi, không ném exception).
     */
    protected boolean isElementDisplayedAfterWaiting(String locator, String... restParams) {
        return isElementDisplayedWithin(locator, longTimeout, restParams);
    }

    protected boolean isElementSelected(String locator) {
        return getElement(locator).isSelected();
    }

    protected boolean isElementEnabled(String locator) {
        return getElement(locator).isEnabled();
    }

    /**
     * Chờ iframe sẵn sàng rồi chuyển vào iframe đó.
     */
    protected void switchToFrame(String locator) {
        getWait().until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(getByLocator(locator)));
    }

    protected void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    protected void hoverToElement(String locator) {
        new Actions(driver).moveToElement(getElement(locator)).perform();
    }

    protected void hoverToElement(String locator, String... restParams) {
        new Actions(driver).moveToElement(getElement(getDynamicLocator(locator, restParams))).perform();
    }

    protected void doubleClickToElement(String locator) {
        new Actions(driver).doubleClick(getElement(locator)).perform();
    }

    protected void rightClickToElement(String locator) {
        new Actions(driver).contextClick(getElement(locator)).perform();
    }

    protected void dragAndDropToElement(String sourceXpath, String targetXpath) {
        new Actions(driver).dragAndDrop(getElement(sourceXpath), getElement(targetXpath)).perform();
    }

    protected void sendKeyboardToElement(String locator, Keys key) {
        new Actions(driver).sendKeys(getElement(locator), key).perform();
    }

    protected void pressEnterKey() {
        new Actions(driver).keyDown(Keys.ENTER).perform();
    }

    protected void pressTabKey() {
        new Actions(driver).keyDown(Keys.TAB).perform();
    }

    protected Object executeForBrowser(String javaScript) {
        return ((JavascriptExecutor) driver).executeScript(javaScript);
    }

    protected String getInnerText() {
        return (String) ((JavascriptExecutor) driver).executeScript("return document.documentElement.innerText;");
    }

    protected boolean isExpectedTextInInnerText(String expectedText) {
        String actualText = (String) ((JavascriptExecutor) driver)
                .executeScript("return document.documentElement.innerText.match('" + expectedText + "')[0];");
        return actualText.equals(expectedText);
    }

    protected void scrollToBottomPage() {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
    }

    protected void navigateToUrlByJS(String url) {
        ((JavascriptExecutor) driver).executeScript("window.location = '" + url + "'");
        waitForPageLoaded();
    }

    protected void clickToElementByJS(String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", getElement(locator));
    }

    protected void clickToElementByJS(String locator, String... restParams) {
        clickToElementByJS(getDynamicLocator(locator, restParams));
    }

    protected void scrollToElementOnTop(String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getElement(locator));
    }

    /**
     * Cuộn tức thì (bỏ qua smooth scroll của trang) để element nằm giữa màn hình.
     * Dùng trước khi bấm element bị thanh nav dính (sticky) che.
     */
    protected void scrollToElementOnCenter(String locator) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", getElement(locator));
    }

    protected void scrollToElementOnDown(String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", getElement(locator));
    }

    protected void setAttributeInDOM(String locator, String attributeName, String attributeValue) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].setAttribute('" + attributeName + "', '" + attributeValue + "');", getElement(locator));
    }

    protected void removeAttributeInDOM(String locator, String attributeRemove) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('" + attributeRemove + "');", getElement(locator));
    }

    protected void sendKeyToElementByJS(String locator, String value) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].setAttribute('value', '" + value + "')", getElement(locator));
    }

    protected String getAttributeInDOM(String locator, String attributeName) {
        return (String) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].getAttribute('" + attributeName + "');", getElement(locator));
    }

    protected String getElementValidationMessage(String locator) {
        return (String) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validationMessage;", getElement(locator));
    }

    protected boolean isImageLoaded(String locator) {
        return (boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].complete && typeof arguments[0]."
                + "naturalWidth != 'undefined' && arguments[0].naturalWidth > 0", getElement(locator));
    }

    protected boolean isPageLoadedSuccess() {
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        ExpectedCondition<Boolean> jQueryLoad = webDriver ->
                (Boolean) jsExecutor.executeScript("return (window.jQuery == null) || (jQuery.active === 0);");
        ExpectedCondition<Boolean> jsLoad = webDriver ->
                jsExecutor.executeScript("return document.readyState").toString().equals("complete");
        WebDriverWait explicitWait = getWait();
        return explicitWait.until(jQueryLoad) && explicitWait.until(jsLoad);
    }

    /**
     * Chờ trang tải xong (document.readyState = complete và jQuery không còn request nào).
     */
    protected void waitForPageLoaded() {
        isPageLoadedSuccess();
    }

    protected void waitForElementVisible(String locator) {
        getWait().until(ExpectedConditions.visibilityOfElementLocated(getByLocator(locator)));
    }

    /**
     * Chờ thuộc tính của element bằng đúng giá trị mong đợi, ví dụ ô nhập đã nhận đủ chữ vừa gõ.
     */
    protected void waitForElementAttributeToBe(String locator, String attributeName, String expectedValue) {
        getWait().until(ExpectedConditions.attributeToBe(getByLocator(locator), attributeName, expectedValue));
    }

    protected void waitForElementVisible(String locator, String... restParams) {
        waitForElementVisible(getDynamicLocator(locator, restParams));
    }

    protected void waitForElementPresence(String locator) {
        getWait().until(ExpectedConditions.presenceOfElementLocated(getByLocator(locator)));
    }

    protected void waitForListElementVisible(String locator) {
        getWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(getByLocator(locator)));
    }

    protected void waitForListElementVisible(String locator, String... restParams) {
        waitForListElementVisible(getDynamicLocator(locator, restParams));
    }

    protected void waitForElementClickable(String locator) {
        getWait().until(ExpectedConditions.elementToBeClickable(getByLocator(locator)));
    }

    protected void waitForElementClickable(String locator, String... restParams) {
        waitForElementClickable(getDynamicLocator(locator, restParams));
    }

    protected void waitForElementClickable(WebElement element) {
        getWait().until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void waitForElementInvisible(String locator) {
        getWait().until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(locator)));
    }

    protected Alert waitForAlertPresence() {
        return getWait().until(ExpectedConditions.alertIsPresent());
    }

    /**
     * Chờ tới khi condition trả về true, kiểm tra lại sau mỗi pollingInSecond giây.
     * Dùng cho việc cần thao tác lại mỗi lần kiểm tra, ví dụ bấm refresh hộp thư tới khi có mail.
     */
    protected void waitForCondition(ExpectedCondition<Boolean> condition, long timeoutInSecond, long pollingInSecond) {
        getWait(timeoutInSecond).pollingEvery(Duration.ofSeconds(pollingInSecond)).until(condition);
    }

    private WebDriverWait getWait() {
        return getWait(longTimeout);
    }

    private WebDriverWait getWait(long timeoutInSecond) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSecond));
    }
}
