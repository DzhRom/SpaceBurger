package apitest;

import apitest.pogo.ingredients.deserialization.Data;
import apitest.pogo.ingredients.deserialization.Ingredients;
import apitest.step.ApiStepIngredients;
import jdk.jfr.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import webtest.step.StepMainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestIngredients {
    private ApiStepIngredients apiStepIngredients;
    private StepMainPage stepMainPage;

    @BeforeEach
    public void setUp() {
        apiStepIngredients = new ApiStepIngredients();
        stepMainPage = new StepMainPage();
    }

    @Description("Проверка поля ингредиента")
    @Test
    void testIngredientFieldID(){
        Ingredients ingredients = apiStepIngredients.getIngredients();
        Data[] data = ingredients.getData();
        for (int i = 0; i < data.length; i++) {
            assertTrue(apiStepIngredients.isId(i), "Поле id пустое. Индекс " + i );
        }
    }
    @Description("Проверка поля ингредиента")
    @Test
    void testIngredientFieldName(){
        Ingredients ingredients = apiStepIngredients.getIngredients();
        Data[] data = ingredients.getData();
        for (int i = 0; i < data.length; i++) {
            assertTrue(apiStepIngredients.isName(i), "Поле name пустое. Индекс " + i );
        }
    }
    @Description("Проверка поля ингредиента")
    @Test
    void testIngredientFieldType(){
        Ingredients ingredients = apiStepIngredients.getIngredients();
        Data[] data = ingredients.getData();
        for (int i = 0; i < data.length; i++) {
            assertTrue(apiStepIngredients.isType(i), "Поле type пустое. Индекс " + i );
        }
    }
    @Description("Проверка поля ингредиента")
    @Test
    void testIngredientFieldProteins(){
        Ingredients ingredients = apiStepIngredients.getIngredients();
        Data[] data = ingredients.getData();
        for (int i = 0; i < data.length; i++) {
            assertTrue(apiStepIngredients.isProteins(i), "Поле proteins пустое. Индекс " + i );
        }
    }
    @Description("Проверка поля ингредиента")
    @Test
    void testIngredientFieldFat(){
        Ingredients ingredients = apiStepIngredients.getIngredients();
        Data[] data = ingredients.getData();
        for (int i = 0; i < data.length; i++) {
            assertTrue(apiStepIngredients.isFat(i), "Поле fat пустое. Индекс " + i );
        }
    }


}
