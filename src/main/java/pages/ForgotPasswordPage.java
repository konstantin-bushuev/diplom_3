package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static config.EnvConfig.*;

public class ForgotPasswordPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By loginLink = By.xpath(".//a[text()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITLY_TIMEOUT));
    }

    @Step("Нажать ссылку \"Войти\"")
    public LoginPage clickOnLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink));
        driver.findElement(loginLink).click();
        return new LoginPage(driver);
    }
}
