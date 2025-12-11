package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static config.EnvConfig.*;

public class MainPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By orderButton = By.xpath(".//button[text()='Оформить заказ']");
    private final By accountButton = By.xpath(".//a/p[text()='Личный Кабинет']");
    private final By titleBun = By.xpath(".//span[text()='Булки']/parent::div");
    private final By titleSauce = By.xpath(".//span[text()='Соусы']/parent::div");
    private final By titleFilling = By.xpath(".//span[text()='Начинки']/parent::div");
    private final String selectedClass = "tab_tab_type_current";

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITLY_TIMEOUT));
    }

    @Step("Открыть главную страницу")
    public void openMainPage() {
        driver.get(BASE_URL);
    }

    @Step("Нажать кнопку \"Войти в аккаунт\"")
    public LoginPage clickOnLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        driver.findElement(loginButton).click();
        return new LoginPage(driver);
    }

    @Step("Нажать кнопку \"Личный Кабинет\"")
    public LoginPage clickOnAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(accountButton));
        driver.findElement(accountButton).click();
        return new LoginPage(driver);
    }

    @Step("Определение видимости кнопки \"Оформить заказ\"")
    public boolean isOrderButtonVisible() {
         wait.until(ExpectedConditions.visibilityOfElementLocated(orderButton));
         return driver.findElement(orderButton).isDisplayed();
    }

    @Step("Выбрать раздел \"Булки\"")
    public void selectTitleBun() {
        selectTitle(titleBun);
    }

    @Step("Выбрать раздел \"Соусы\"")
    public void selectTitleSauce() {
        selectTitle(titleSauce);
    }

    @Step("Выбрать раздел \"Начинки\"")
    public void selectTitleFilling() {
        selectTitle(titleFilling);
    }

    @Step("Определение, что раздел \"Булки\" выбран")
    public boolean isTitleBunSelected() {
        return isTitleSelected(titleBun);
    }

    @Step("Определение, что раздел \"Соусы\" выбран")
    public boolean isTitleSauceSelected() {
        return isTitleSelected(titleSauce);
    }

    @Step("Определение, что раздел \"Начинки\" выбран")
    public boolean isTitleFillingSelected() {
        return isTitleSelected(titleFilling);
    }

       public void selectTitle(By selector) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(selector));
            driver.findElement(selector).click();
        } catch (Exception e) {
        }
    }

    private boolean isTitleSelected(By selector) {
        try {
            wait.until(ExpectedConditions.attributeContains(
                    selector,
                    "class",
                    selectedClass));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
