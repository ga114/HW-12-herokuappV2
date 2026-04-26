package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileDownloadTest extends BaseTest {

    private static final String DOWNLOAD_PATH = System.getProperty("user.dir") + "/downloads";

    @Test
    public void testFileDownload() throws InterruptedException {
        // Открываем страницу
        driver.get("https://the-internet.herokuapp.com/download");

        // Находим и кликаем по ссылке на файл
        String fileName = "some-file.txt";
        WebElement fileLink = driver.findElement(By.linkText(fileName));
        fileLink.click();

        // Ждем скачивания (простой вариант)
        Thread.sleep(3000);

        // Проверяем наличие файла
        Path downloadedFile = Paths.get(DOWNLOAD_PATH, fileName);
        Assert.assertTrue(Files.exists(downloadedFile),
                "Файл " + fileName + " не найден в папке загрузок!");

        // Удаляем файл после теста
        try {
            Files.deleteIfExists(downloadedFile);
        } catch (Exception e) {
            // игнорируем ошибку удаления
        }
    }
}