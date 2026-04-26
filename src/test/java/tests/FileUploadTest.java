package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FileUploadPage;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileUploadTest extends tests.BaseTest {

    @Test
    public void testFileUpload() throws Exception {
        // Создаем временный файл для теста
        Path tempFile = Files.createTempFile("test-upload-", ".txt");
        Files.writeString(tempFile, "Test content");
        String fileName = tempFile.getFileName().toString();

        FileUploadPage page = new FileUploadPage(driver);
        page.open();

        // Загрузить файл
        page.uploadFile(tempFile.toAbsolutePath().toString());

        // Проверить, что имя файла на странице совпадает
        String uploadedName = page.getUploadedFileName();
        Assert.assertEquals(uploadedName, fileName,
                "Имя загруженного файла не совпадает!");

        // Очистка
        Files.deleteIfExists(tempFile);
    }
}