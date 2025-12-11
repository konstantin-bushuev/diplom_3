package pages;

import api_user.User;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static config.EnvConfig.*;

public class RegisterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By loginLink = By.xpath(".//a[text()='Войти']");
    private final By nameField = By.xpath(".//label[text()='Имя']/parent::div/input");
    private final By emailField = By.xpath(".//label[text()='Email']/parent::div/input");
    private final By passwordField = By.xpath(".//input[@name='Пароль']");
    private final By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private final By passwordErrorMessage = By.xpath(".//p[text()='Некорректный пароль']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITLY_TIMEOUT));
    }

    @Step("Нажать ссылку \"Войти\"")
    public LoginPage clickOnLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink));
        driver.findElement(loginLink).click();
        return new LoginPage(driver);
    }

    public void sendUserDataAndRegister(User user) {
        sendUserName(user);
        sendUserEmail(user);
        sendUserPassword(user);
        clickOnRegisterButton();
    }

    @Step("Ввести имя пользователя")
    public void sendUserName(User user) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
        driver.findElement(nameField).clear();
        driver.findElement(nameField).sendKeys(user.getName());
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

    @Step("Нажать кнопку \"Зарегистрироваться\"")
    public void clickOnRegisterButton() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton));
        driver.findElement(registerButton).click();
    }

    @Step("Определение видимости сообщения об ошибке \"Некорректный пароль\"")
    public boolean isPasswordErrorMessageVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordErrorMessage));
        return driver.findElement(passwordErrorMessage).isDisplayed();
    }
}
