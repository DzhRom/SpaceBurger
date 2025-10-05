package webtest.step.pageobjects;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class RegistrationPage {

    public SelenideElement fieldName(){
       return  $("[class='text input__textfield text_type_main-default']").as("Поле Имя");
    }

    public ElementsCollection fieldEmail(){
        return (ElementsCollection)$$("[name='name']").as("Поле Email");
    }

    public SelenideElement passwordFiel(){
        return $("[type='password']").as("Поле Пароль");
    }

    public SelenideElement buttonRegistration(){
        return $("[class='button_button__33qZ0 button_button_type_primary__1O7Bx button_button_size_medium__3zxIa']").as("Кнопка Зарегистрировать");
    }

    public SelenideElement errorMessagePassword(){
        return $("[class='input__error text_type_main-default']").as("Ошибка Некорректный пароль");
    }

    public SelenideElement errorMessageUserExist(){
        return $("[class='input__error text_type_main-default']").as("Сообщение красного цвета Такой пользователь уже существует");
    }

}
