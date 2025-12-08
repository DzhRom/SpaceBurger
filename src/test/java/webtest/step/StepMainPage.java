package webtest.step;

import apitest.pogo.ingredients.deserialization.Data;
import apitest.pogo.ingredients.deserialization.Ingredients;
import apitest.step.ApiStepIngredients;
import webtest.step.pageobjects.MainPage;

import java.util.Random;

import static com.codeborne.selenide.Selenide.actions;

public class StepMainPage {

    MainPage mainPage = new MainPage();
    ApiStepIngredients apiStepIngredients = new ApiStepIngredients();

    public String stepGetPriceIngredient(String product){
        String price = mainPage.getPriceIngredient(product).getText();
        return price;
    }

    //@Step("Перетаскивание случайного ингредиента")
    public void dragAndDropIngredient(){
        Ingredients ingr = apiStepIngredients.getIngredients();
        Data[] product = ingr.getData();
        Random rand = new Random();
        String productName = product[rand.nextInt(product.length - 0) ].getName();
        actions().dragAndDrop(mainPage.getPriceIngredient(productName), mainPage.constructorField() ).perform();
    }

    public String constructorPriceIngredient(){
        Ingredients ingr = apiStepIngredients.getIngredients();
        Data[] product = ingr.getData();
        Random rand = new Random();
        int sumPrice = 0;
        for (int i =0; i < 3; i++){
            int price = 0;
            int index = rand.nextInt(product.length - 2) + 2;
            String productName = product[index].getName();
            price = product[index].getPrice();
            sumPrice += price;
            System.out.println(productName);
            System.out.println(sumPrice);
            actions().dragAndDrop(mainPage.getPriceIngredient(productName), mainPage.constructorField() ).perform();
        }
        return String.valueOf(sumPrice);
    }

    
    public String getSumPriceIngredient(){
        return mainPage.sumPrice().getText();
    }
}
