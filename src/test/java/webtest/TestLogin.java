package webtest;

import apitest.pogo.user.serilialization.UserJson;
import apitest.step.ApiStepUsers;
import com.codeborne.selenide.WebDriverRunner;
import jdk.jfr.Description;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import webtest.step.StepLogin;
import webtest.step.pageobjects.models.Constants;

import static org.junit.jupiter.api.Assertions.*;


public class TestLogin {

    private WebDriver driver = new ChromeDriver();
    private StepLogin stepLogin;
    ApiStepUsers apiStepUsers;
    UserJson user = new UserJson("Roman", "Roman@Roman.ru", "qwerty");
    UserJson userLog = new UserJson("Roman@Roman.ru", "qwerty");




    @BeforeEach
    void setUp() {

        WebDriverRunner.setWebDriver(driver);
        stepLogin = new StepLogin();
        driver.get(Constants.URL_LOGIN);
        apiStepUsers = new ApiStepUsers();
        apiStepUsers.stepCreatUser(user);
    }

    @AfterEach
    void tearDown() {
        apiStepUsers.checkUserExists(userLog);
        driver.quit();
    }

    @Description("Тест входа в систему с валидным логином и паролем")
    @DisplayName("test Login Email True")
    @ParameterizedTest
    @CsvFileSource(resources = "loginUserEmailTrue.csv")
    public void testLoginEmailTrue(String email, String password) {
        stepLogin.stepSetDataLogin(email, password);
        stepLogin.clickLoginButton();
        assertTrue(stepLogin.stepDisplayMainPage());
    }
    @Description("Тест входа в систему с не валидным логином и валидным паролем")
    @DisplayName("test Login Email False")
    @ParameterizedTest
    @CsvFileSource(resources = "loginUserEmailFalse.csv")
    public void testLoginEmailFalse(String email, String password) {
        stepLogin.stepSetDataLogin(email, password);
        stepLogin.clickLoginButton();
        assertTrue(stepLogin.stepDisplayLogInPage());
    }


    @Description("Тест входа в систему с валидным логином и валидным паролем")
    @DisplayName("test Login Password True")
    @ParameterizedTest
    @CsvFileSource(resources = "loginUserPasswordTrue.csv")
    public void testLoginPasswordTrue(String email,String password) {
        stepLogin.stepSetDataLogin(email, password);
        stepLogin.clickLoginButton();
        assertTrue(stepLogin.stepDisplayMainPage());
    }
    @Description("Тест входа в систему с валидным логином и не валидным паролем")
    @DisplayName("test Login Password False")
    @ParameterizedTest
    @CsvFileSource(resources = "loginUserPasswordFalse.csv")
    public void testLoginPasswordFalse(String email,String password) {
        stepLogin.stepSetDataLogin(email, password);
        stepLogin.clickLoginButton();
        assertTrue(stepLogin.stepDisplayErrorMessagePassword(), "Не появляется сообщение об ошибки Неверный пароль");
    }

}
