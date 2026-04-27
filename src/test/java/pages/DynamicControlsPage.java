package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicControlsPage extends BasePage {

    @FindBy(css = "button[onclick='swapCheckbox()']")
    private WebElement removeAddButton;

    @FindBy(css = "button[onclick='swapInput()']")
    private WebElement enableDisableButton;

    @FindBy(id = "checkbox")
    private WebElement checkbox;

    @FindBy(id = "message")
    private WebElement message;

    @FindBy(css = "input[type='text']")
    private WebElement textInput;

    public DynamicControlsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL + "/dynamic_controls");
    }

    public void clickRemoveButton() {
        removeAddButton.click();
    }

    public void waitForGoneMessage() {
        wait.until(ExpectedConditions.textToBePresentInElement(message, "It's gone"));
    }

    public boolean isCheckboxPresent() {
        // Если элемент не найден - возвращаем false
        try {
            return checkbox.isDisplayed();
        } catch (org.openqa.selenium.NoSuchElementException e) {
            return false;
        }
    }

    public boolean isInputDisabled() {
        return !textInput.isEnabled();
    }

    public void clickEnableButton() {
        enableDisableButton.click();
    }

    public void waitForEnabledMessage() {
        wait.until(ExpectedConditions.textToBePresentInElement(message, "It's enabled!"));
    }

    public boolean isInputEnabled() {
        return textInput.isEnabled();
    }
}