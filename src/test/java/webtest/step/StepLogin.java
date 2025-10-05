package webtest.step;

import org.openqa.selenium.WebDriver;
import webtest.TestLogin;
import webtest.step.pageobjects.LoginPage;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.logevents.SelenideLogger.step;

public class StepLogin {

    LoginPage loginPage = new LoginPage();

    public void sendKeysEmail(String email) {

        step("Ввести в поле email ?", () -> {
           loginPage.emailField().shouldBe(enabled).setValue(email);
        });
    }

    public void sendKeysPassword(String password) {
        step("Ввести в поле пароль password ?", () -> {
            loginPage.passwordField().shouldBe(enabled).setValue(password);
        });
    }

    public void clickLoginButton() {
        step("Нажать кнопку Войти", ()-> {
            loginPage.loginButton().shouldBe(enabled).click();
        });
    }

    public boolean stepDisplayErrorMessagePassword(WebDriver driver){
        step("Проверка на появление сообщения Некорректный пароль", ()-> {
            Duration duration = Duration.ofSeconds(1);
            driver.manage().timeouts().implicitlyWait(duration);
        });
        return loginPage.errorMessagePassword().shouldBe(enabled).isDisplayed();
    }

    public void stepSetDataLogin(String email, String password){
        loginPage.emailField().shouldBe(enabled).setValue(email);
        loginPage.passwordField().shouldBe(enabled).setValue(password);
    }

    public boolean stepDisplayMainPage(){
        step("Проверка перехода на главный экран", ()->{});
        return loginPage.mainPage().shouldBe(enabled).isDisplayed();
    }

    public boolean stepDisplayLogInPage(){
        step("Страница входа", ()->{});
        return loginPage.logInPage().shouldBe(enabled).isDisplayed();
    }

}
