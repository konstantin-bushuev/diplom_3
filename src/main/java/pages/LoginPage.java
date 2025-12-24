package pages;

import api_user.User;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static config.EnvConfig.EXPLICITLY_TIMEOUT;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By emailField = By.xpath(".//input[@name='name']");
    private final By passwordField = By.xpath(".//input[@name='Пароль']");
    private final By enterButton = By.xpath(".//button[text()='Войти']");
    private final By registerLink = By.xpath(".//a[text()='Зарегистрироваться']");
    private final By recoverPasswordLink = By.xpath(".//a[text()='Восстановить пароль']");
    private final By enterHeader = By.xpath(".//h2[text()='Вход']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITLY_TIMEOUT));
    }

    public void sendUserDataAndLogin(User user) {
        sendUserEmail(user);
        sendUserPassword(user);
        clickOnEnterButton();
    }

    @Step("Ввести email пользователя")
    public void sendUserEmail(User user) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(user.getEmail());
    }

    @Step("Ввести пароль пользователя")
    public void sendUserPassword(User user) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(user.getPassword());
    }

    @Step("Нажать кнопку \"Войти\"")
    public void clickOnEnterButton() {
        wait.until(ExpectedConditions.elementToBeClickable(enterButton));
        driver.findElement(enterButton).click();
    }

    @Step("Нажать ссылку \"Зарегистрироваться\"")
    public RegisterPage clickOnRegisterLink() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink));
        driver.findElement(registerLink).click();
        return new RegisterPage(driver);
    }

    @Step("Нажать ссылку \"Восстановить пароль\"")
    public ForgotPasswordPage clickOnRecoverPasswordLink() {
        wait.until(ExpectedConditions.elementToBeClickable(recoverPasswordLink));
        driver.findElement(recoverPasswordLink).click();
        return new ForgotPasswordPage(driver);
    }

    @Step("Определение видимости заголовка \"Вход\"")
    public boolean isEnterHeaderVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(enterHeader));
        return driver.findElement(enterHeader).isDisplayed();
    }
}
