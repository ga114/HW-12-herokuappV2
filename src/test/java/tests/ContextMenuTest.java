package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContextMenuPage;

public class ContextMenuTest extends tests.BaseTest {

    @Test
    public void testContextMenu() {
        ContextMenuPage page = new ContextMenuPage(driver);
        page.open();

        // Правый клик по элементу
        page.rightClickOnHotSpot();

        // Валидация текста на алерте
        String alertText = page.getAlertText();
        Assert.assertEquals(alertText, "You selected a context menu",
                "Текст алерта не совпадает!");

        // Закрытие алерта
        page.acceptAlert();
    }
}