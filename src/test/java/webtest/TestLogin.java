package webtest;

import apitest.pogo.user.deserialization.UserJson;
import apitest.step.ApiStepUsers;
import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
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


    @ParameterizedTest
    @CsvFileSource(resources = "loginUserEmail.csv")
    public void testLoginEmail(String email, String password, boolean expected) {
        stepLogin.stepSetDataLogin(email, password);
        stepLogin.clickLoginButton();
        if (expected) {
            assertTrue(stepLogin.stepDisplayMainPage());
        } else {
            assertTrue(stepLogin.stepDisplayLogInPage());
        }
    }


    @ParameterizedTest
    @CsvFileSource(resources = "loginUserPassword.csv")
    public void testLoginPassword(String email,String password, boolean expected) {
        stepLogin.stepSetDataLogin(email, password);
        stepLogin.clickLoginButton();
        if (expected) {
            assertTrue(stepLogin.stepDisplayMainPage());
        } else {
            assertTrue(stepLogin.stepDisplayErrorMessagePassword(driver), "??? ????????? ???????????? ??????");
        }
    }


    @Test
    void testSendKeysFieldEmail(){
        stepLogin.sendKeysEmail("Rofd");
        stepLogin.sendKeysPassword("Rofd");
        stepLogin.clickLoginButton();
    }

}
