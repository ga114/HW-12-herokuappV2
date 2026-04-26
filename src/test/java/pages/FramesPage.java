package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FramesPage extends BasePage {

    @FindBy(css = "a[href='/iframe']")
    private WebElement iFrameLink;

    public FramesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL + "/frames");
    }

    public void openIFrame() {
        iFrameLink.click();
    }

    public String getIFrameParagraphText() {
        // Переключаемся во фрейм
        driver.switchTo().frame("mce_0_ifr");

        WebElement paragraph = driver.findElement(
                org.openqa.selenium.By.id("tinymce")).findElement(
                org.openqa.selenium.By.tagName("p"));

        String text = paragraph.getText();

        // Возвращаемся к основному контенту
        driver.switchTo().defaultContent();

        return text;
    }
}