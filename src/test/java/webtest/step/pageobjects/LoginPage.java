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

    public SelenideElement errorMessagePassword(){
        return $("[class='input__error text_type_main-default']").as("Сообщение Некорректный пароль");
    }

    public SelenideElement mainPage(){
        return $("[class='text text_type_main-large mb-5 mt-10']").as("Главный экран");
    }

    public SelenideElement logInPage(){
        return $("[class='Auth_login__3hAey']").as("Страница входа");
    }

}
