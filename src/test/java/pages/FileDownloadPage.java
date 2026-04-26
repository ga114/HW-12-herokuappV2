package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class FileDownloadPage extends BasePage {

    @FindBy(css = ".example a")
    private List<WebElement> downloadLinks;

    public FileDownloadPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL + "/download");
    }

    public void downloadFileByName(String fileName) {
        for (WebElement link : downloadLinks) {
            if (link.getText().equals(fileName)) {
                link.click();
                return;
            }
        }
        throw new RuntimeException("Файл " + fileName + " не найден на странице");
    }
}