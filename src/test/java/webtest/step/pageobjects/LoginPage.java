package webtest.step.pageobjects;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    public SelenideElement emailField(){
        return $("[name='name']").as("Поле ввода email");
    }

    public SelenideElement passwordField(){
        return $("[type='password']").as("Поле ввода пароля");
    }

    public SelenideElement loginButton(){
        return $("[class='button_button__33qZ0 button_button_type_primary__1O7Bx button_button_size_medium__3zxIa']").as("Кнопка Войти");
    }

}
