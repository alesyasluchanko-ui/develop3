package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;

    // Кнопки входа
    private final By loginAccountButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//a[@href='/account']");
    private final By makeOrderButton = By.xpath("//button[text()='Оформить заказ']");

    // Вкладки конструктора
    private final By bunsTab = By.xpath("//span[text()='Булки']/parent::div");
    private final By saucesTab = By.xpath("//span[text()='Соусы']/parent::div");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']/parent::div");

    // Активная вкладка (содержит класс tab_tab_type_current)
    private final By activeTab = By.xpath("//div[contains(@class, 'tab_tab_type_current')]/span");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Нажать кнопку 'Войти в аккаунт' на главной")
    public void clickLoginAccountButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(loginAccountButton)).click();
    }

    @Step("Нажать кнопку 'Личный кабинет'")
    public void clickPersonalAccountButton() {
        org.openqa.selenium.WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(personalAccountButton));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }



    @Step("Проверить, что отображается кнопка 'Оформить заказ' (пользователь авторизован)")
    public boolean isMakeOrderButtonDisplayed() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(makeOrderButton)).isDisplayed();
    }

    @Step("Переключиться на раздел 'Булки'")
    public void clickBunsTab() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(bunsTab)).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(activeTab, "Булки"));
    }


    @Step("Переключиться на раздел 'Соусы'")
    public void clickSaucesTab() {
        driver.findElement(saucesTab).click();
    }

    @Step("Переключиться на раздел 'Начинки'")
    public void clickFillingsTab() {
        driver.findElement(fillingsTab).click();
    }

    @Step("Получить название активного раздела конструктора")
    public String getActiveTabText() {
        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(activeTab)).getText();
    }
}
