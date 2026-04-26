package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FramesPage;

public class FramesTest extends tests.BaseTest {

    @Test
    public void testIFrame() {
        FramesPage page = new FramesPage(driver);
        page.open();

        // Открыть iFrame
        page.openIFrame();

        // Проверить текст внутри параграфа
        String text = page.getIFrameParagraphText();
        Assert.assertEquals(text, "Your content goes here.",
                "Текст в iFrame не совпадает!");
    }
}