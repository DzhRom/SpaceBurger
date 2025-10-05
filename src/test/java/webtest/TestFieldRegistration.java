package webtest;

import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import webtest.step.StepRegistration;
import webtest.step.pageobjects.models.Constants;

import static org.junit.jupiter.api.Assertions.*;

public class TestFieldRegistration {
    WebDriver driver = new ChromeDriver();
    StepRegistration stepRegistration;



    @BeforeEach
    public void setUp() {
        WebDriverRunner.setWebDriver(driver);
        stepRegistration = new StepRegistration();
        driver.get(Constants.URL_REGISTER);


    }

    @AfterEach
    public void tearDown() {

        driver.quit();
    }


    @Test
    public void testSetValueName() {
        stepRegistration.stepSetValueFieldName("Roman");
    }

    @ParameterizedTest
    @CsvFileSource(resources = "passwordParam.csv")
    void testSetValuePassword(String password, Boolean expected){
        stepRegistration.stepSetValueFieldPassword(password);
        stepRegistration.stepClickButtonReg();
        assertEquals(expected, stepRegistration.stepEnabledErrorPassword(driver));
    }


    @ParameterizedTest
    @CsvFileSource(resources = "creatUserPassword.csv")
    void testRegisterUserPassword(String password, Boolean expected) {
        stepRegistration.stepSetValueFieldPassword(password);
        stepRegistration.stepClickButtonReg();
        assertEquals(expected, stepRegistration.stepEnabledErrorPassword(driver));
    }
}
