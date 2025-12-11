import api_user.User;
import api_user.UserSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import net.datafaker.Faker;
import org.junit.*;
import pages.ForgotPasswordPage;
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;

@Feature("Логин пользователя")
public class LoginTest extends BaseTest{
    private MainPage mainPage;

    private User user;
    private UserSteps userSteps = new UserSteps();
    Faker faker = new Faker();

    @Before
    public void setUp() {
        mainPage = new MainPage(driver);

        user = new User();
        user
                .setEmail(faker.internet().emailAddress())
                .setPassword(faker.regexify("[a-z0-9]{8}"))
                .setName(faker.name().firstName());
        userSteps.createUser(user);
    }

    @Test
    @DisplayName("Успешный вход по кнопке \"Войти в аккаунт\"")
    public void loginByLoginButton() {
        mainPage.openMainPage();
        LoginPage loginPage = mainPage.clickOnLoginButton();
        loginPage.sendUserDataAndLogin(user);
        Assert.assertTrue("Вход не произошёл /кнопка Оформить заказ отсутствует", mainPage.isOrderButtonVisible());
    }

    @Test
    @DisplayName("Успешный вход по кнопке \"Личный Кабинет\"")
    public void loginByAccountButton() {
        mainPage.openMainPage();
        LoginPage loginPage = mainPage.clickOnAccountButton();
        loginPage.sendUserDataAndLogin(user);
        Assert.assertTrue("Вход не произошёл /кнопка Оформить заказ отсутствует", mainPage.isOrderButtonVisible());
    }

    @Test
    @DisplayName("Успешный вход через кнопку в форме регистрации")
    public void loginByButtonOnRegistrationPage() {
        mainPage.openMainPage();
        LoginPage loginPage = mainPage.clickOnAccountButton();
        RegisterPage registerPage = loginPage.clickOnRegisterLink();
        loginPage = registerPage.clickOnLoginLink();
        loginPage.sendUserDataAndLogin(user);
        Assert.assertTrue("Вход не произошёл /кнопка Оформить заказ отсутствует", mainPage.isOrderButtonVisible());
    }

    @Test
    @DisplayName("Успешный вход через кнопку в форме восстановления пароля")
    public void loginByButtonOnForgotPasswordPage() {
        mainPage.openMainPage();
        LoginPage loginPage = mainPage.clickOnAccountButton();
        ForgotPasswordPage forgotPasswordPage = loginPage.clickOnRecoverPasswordLink();
        loginPage = forgotPasswordPage.clickOnLoginLink();
        loginPage.sendUserDataAndLogin(user);
        Assert.assertTrue("Вход не произошёл /кнопка Оформить заказ отсутствует", mainPage.isOrderButtonVisible());
    }

    @After
    public void removeTestData() {
        try {
            userSteps.deleteUser(user);
        } catch (Exception e) {
        }
    }
}
