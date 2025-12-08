package webtest.step.pageobjects;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage {

    public SelenideElement getPriceIngredient(String product) {
        return $x("//*[text()='" + product + "']/..//*[@class='BurgerIngredient_ingredient__price__3p5Rm text text_type_digits-default mb-1 mt-1']").as("Выбор продукта");
    }

    public SelenideElement constructorField(){
        return $("[class='BurgerConstructor_basket__29Cd7 mt-25 ']").as("Поле конструктора бургера");
    }

    public SelenideElement findConstructorField(String product){
        return $x(".//span[@class='constructor-element__row']/span[text()='" + product + "']").as("Поиск элемента в поле конструктора");
    }

    public SelenideElement sumPrice(){
        return $("[class='text text_type_digits-medium mr-3'").as("Общая сумма заказа в конструкторе");
    }
}
