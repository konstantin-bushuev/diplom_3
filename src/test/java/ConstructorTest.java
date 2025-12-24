import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import pages.MainPage;

@Feature("Переключение разделов в конструкторе")
public class ConstructorTest extends BaseTest{

    private MainPage mainPage;

    @Before
    public void setUp() {
        mainPage = new MainPage(driver);
    }

    @Test
    @DisplayName("Можно выбрать раздел \"Булки\"")
    public void checkBunIsSelected() {
        mainPage.openMainPage();
        mainPage.selectTitleBun();
        Assert.assertTrue("Раздел Булки не выбран", mainPage.isTitleBunSelected());
    }

    @Test
    @DisplayName("Можно выбрать раздел \"Соусы\"")
    public void checkSauceIsSelected() {
        mainPage.openMainPage();
        mainPage.selectTitleSauce();
        Assert.assertTrue("Раздел Соусы не выбран", mainPage.isTitleSauceSelected());
    }

    @Test
    @DisplayName("Можно выбрать раздел \"Начинки\"")
    public void checkFillingIsSelected() {
        mainPage.openMainPage();
        mainPage.selectTitleFilling();
        Assert.assertTrue("Раздел Начинки не выбран", mainPage.isTitleFillingSelected());
    }
}


