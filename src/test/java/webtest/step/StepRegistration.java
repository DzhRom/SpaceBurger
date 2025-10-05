package webtest.step;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import webtest.step.pageobjects.RegistrationPage;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.logevents.SelenideLogger.step;

public class StepRegistration {
    RegistrationPage registrationPage = new RegistrationPage();

    public void stepSetValueFieldName(String name){
        step("Ввести значение в поле Имя", ()-> {
            registrationPage.fieldName().shouldBe(enabled).setValue(name);
        });
    }

    public void stepSetValueFielEmail(String value){
        step("Ввести в поле Email", () ->{
            registrationPage.fieldEmail().get(1).shouldBe(enabled).setValue(value);
        });
    }



    public void stepSetValueFieldPassword(String value){
        step("Ввести значение value ? в поле Пароль", ()->{
            registrationPage.passwordFiel().shouldBe(enabled).setValue(value);
        });
    }

    public void stepClickButtonReg(){
        step("Нажать кнопку Зарегистрироваться", ()->{
            registrationPage.buttonRegistration().shouldBe(enabled).click();
        });
    }

    public Boolean stepEnabledErrorPassword(WebDriver driver){
        step("Проверка появления ошибки Некорректный пароль", ()-> {
            Duration duration = Duration.ofSeconds(1);
            driver.manage().timeouts().implicitlyWait(duration);
        });
            return registrationPage.errorMessagePassword().isDisplayed();
    }

    public Boolean stepEnabledErrorUserExists(WebDriver driver){
        step("Проверка на появление сообщения Такой пользователь уже существует", ()->{
            Duration duration = Duration.ofSeconds(1);
            driver.manage().timeouts().implicitlyWait(duration);
        });
            return registrationPage.errorMessageUserExist().isDisplayed();
    }

    public void setUserData(String name, String email, String password){
        stepSetValueFieldName(name);
        stepSetValueFielEmail(email);
        stepSetValueFieldPassword(password);
    }
}
