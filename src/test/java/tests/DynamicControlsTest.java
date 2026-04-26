package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DynamicControlsPage;

public class DynamicControlsTest extends BaseTest {

    @Test
    public void testDynamicControls() {
        DynamicControlsPage page = new DynamicControlsPage(driver);
        page.open();

        // Часть 1: Remove checkbox
        page.clickRemoveButton();
        page.waitForGoneMessage();

        // Проверить, что чекбокса нет
        Assert.assertFalse(page.isCheckboxPresent(),
                "Чекбокс должен быть удален!");

        // Часть 2: Enable input
        // Найти инпут и проверить, что он disabled
        Assert.assertTrue(page.isInputDisabled(),
                "Инпут должен быть disabled!");

        // Нажать на кнопку Enable
        page.clickEnableButton();
        page.waitForEnabledMessage();

        // Проверить, что инпут enabled
        Assert.assertTrue(page.isInputEnabled(),
                "Инпут должен быть enabled!");
    }
}