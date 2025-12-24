import api_user.User;
import api_user.UserSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import net.datafaker.Faker;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;

@Feature("Регистрация пользователя")
public class RegistrationTest extends BaseTest {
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
    }

    @Test
    @DisplayName("Успешная регистрация пользователя: переданы имя, email, пароль")
    public void UserRegistrationAllDataProvided() {
        mainPage.openMainPage();
        LoginPage loginPage = mainPage.clickOnAccountButton();
        RegisterPage registerPage = loginPage.clickOnRegisterLink();
        registerPage.sendUserDataAndRegister(user);
        Assert.assertTrue("Регистрация не произошла /страница входа не появилась", loginPage.isEnterHeaderVisible());
    }

    @Test
    @DisplayName("Получение ошибки при регистрации пользователя, если передан пароль короче 6 символов: 4")
    public void UserRegistrationIncorrectPasswordProvided() {
        mainPage.openMainPage();
        LoginPage loginPage = mainPage.clickOnAccountButton();
        RegisterPage registerPage = loginPage.clickOnRegisterLink();
        user.setPassword(faker.regexify("[a-z0-9]{4}"));
        registerPage.sendUserDataAndRegister(user);
        Assert.assertTrue("Не получено сообщение об ошибке", registerPage.isPasswordErrorMessageVisible());
    }

    @After
    public void removeTestData() {
        try {
            userSteps.loginUser(user);
            userSteps.deleteUser(user);
        } catch (Exception e) {
        }
    }
}
