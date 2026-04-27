package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FileUploadPage extends BasePage {

    @FindBy(id = "file-upload")
    private WebElement fileInput;

    @FindBy(id = "file-submit")
    private WebElement uploadButton;

    @FindBy(id = "uploaded-files")
    private WebElement uploadedFiles;

    public FileUploadPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL + "/upload");
    }

    public void uploadFile(String filePath) {
        // sendKeys работает с input type="file"
        fileInput.sendKeys(filePath);
        uploadButton.click();
    }

    public String getUploadedFileName() {
        return uploadedFiles.getText().trim();
    }
}