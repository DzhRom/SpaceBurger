package webtest;

import apitest.pogo.ingredients.deserialization.Data;
import apitest.step.ApiStepIngredients;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import jdk.jfr.Description;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import webtest.step.StepMainPage;
import webtest.step.pageobjects.models.Constants;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestMainPage {
    private StepMainPage stepMainPage;
    private ApiStepIngredients apiStepIngredients;

    @BeforeEach
    public void setUp() {
        Configuration.browser = "edge";
        Configuration.browserSize = "1920x1080";
        open(Constants.BASE_URL);
        stepMainPage = new StepMainPage();
        apiStepIngredients = new ApiStepIngredients();
    }
    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    //@Description("Проверка цен отображаемых сайте и цены в API");
    @ParameterizedTest
    @CsvSource({"0", "1", "2", "3" })
    void testEqualsPriceIngredient(int i){
        String product;
        String price;
        Data[] data = apiStepIngredients.getIngredients().getData();
        product = data[i].getName();
        price = String.valueOf(data[i].getPrice());
        assertEquals(stepMainPage.stepGetPriceIngredient(product), price, data[i].getName());
    }

    @Description("Тест перетаскивания ингредиентов")
    @Test
    void testDragAndDrops(){

        stepMainPage.dragAndDropIngredient();
    }

    @Description("Проверка правильности подсчета стоимости")
    @Test
    void testCostOrder(){
        assertEquals(stepMainPage.constructorPriceIngredient(), stepMainPage.getSumPriceIngredient(), "Расчет суммы в конструкторе не верный");
    }


}
