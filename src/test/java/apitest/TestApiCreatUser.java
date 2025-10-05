package apitest;

import apitest.pogo.user.deserialization.UserJson;
import apitest.step.ApiStepUsers;
import io.restassured.response.ValidatableResponse;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.apache.http.HttpStatus.SC_OK;

public class TestApiCreatUser {
    private UserJson userJson = new UserJson("Roman", "RRroman@roman.ru", "111111");
    private UserJson userLog = new UserJson("RRroman@roman.ru", "111111");
    private String accessToken1;
    ApiStepUsers apiStepUsers;
    ValidatableResponse response;


    @BeforeEach
    public void setUp() {
        apiStepUsers = new ApiStepUsers();
        apiStepUsers.checkUserExists(userLog);
    }

    @AfterEach
    public void tearDown() {
        accessToken1 = response.extract().path("accessToken");
        accessToken1 = StringUtils.substringAfter(accessToken1, " ");
        apiStepUsers.deleteUser(accessToken1);
    }



    @Test
    public void testCreateUser() {
        response = apiStepUsers.stepCreatUser(userJson);
        response.statusCode(SC_OK);
    }

}
