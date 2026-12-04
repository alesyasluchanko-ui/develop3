import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pageobject.MainPage;

import static org.junit.Assert.assertEquals;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    public void switchToSaucesTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();

        assertEquals("Соусы", mainPage.getActiveTabText());
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    public void switchToFillingsTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsTab();

        assertEquals("Начинки", mainPage.getActiveTabText());
    }

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    public void switchToBunsTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();
        assertEquals("Соусы", mainPage.getActiveTabText());
        mainPage.clickBunsTab();
        assertEquals("Булки", mainPage.getActiveTabText());
    }
    }
