package webtest;

import apitest.pogo.user.deserialization.UserJson;
import apitest.step.ApiStepUsers;
import com.codeborne.selenide.WebDriverRunner;

import net.datafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import webtest.step.StepRegistration;
import webtest.step.pageobjects.models.Constants;
import webtest.step.pageobjects.models.FakerUser;

import static org.junit.jupiter.api.Assertions.*;

public class TestRegistration {

    WebDriver driver = new ChromeDriver();
    StepRegistration stepRegistration;
    UserJson userLog;
    ApiStepUsers stepUsers;
    FakerUser fakerUser = new FakerUser();

    String name;
    String email;
    String password;

    @BeforeEach
    public void setUp() {
        WebDriverRunner.setWebDriver(driver);
        stepRegistration = new StepRegistration();
        driver.get(Constants.URL_REGISTER);
    }

    @AfterEach
    public void tearDown() {
        stepUsers.checkUserExists(userLog);
        driver.quit();
    }


    @ParameterizedTest
    @CsvFileSource(resources = "creatUser.csv")
    void testRegisterUser(String name, String email, String password, boolean expected) {
        userLog = new UserJson(email, password);
        stepUsers = new ApiStepUsers();
        stepUsers.checkUserExists(userLog);
        stepRegistration.setUserData(name, email, password);
        stepRegistration.stepClickButtonReg();
        if (expected){
        assertFalse(stepRegistration.stepEnabledErrorUserExists(driver));
        assertFalse(stepRegistration.stepEnabledErrorPassword(driver));
        } else {assertTrue(stepRegistration.stepEnabledErrorUserExists(driver));
        assertTrue(stepRegistration.stepEnabledErrorPassword(driver));}
    }

    @Test
    void testRepeatRegistration(){
        userLog = fakerUser.fakerUser();
        stepUsers = new ApiStepUsers();
        stepUsers.stepCreatUser(userLog);
        stepRegistration.setUserData(userLog.getName(), userLog.getEmail(), userLog.getPassword());
        stepRegistration.stepClickButtonReg();
        assertTrue(stepRegistration.stepEnabledErrorUserExists(driver));
    }

}
