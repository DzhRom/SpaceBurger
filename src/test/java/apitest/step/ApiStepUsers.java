package apitest.step;

import apitest.pogo.user.deserialization.UserJson;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.apache.commons.lang3.StringUtils;
import webtest.step.pageobjects.models.Constants;

import static io.restassured.RestAssured.given;
import static org.apache.http.HttpStatus.SC_OK;

public class ApiStepUsers {

    public static RequestSpecification requestSpecification(){
        return given()
                .header("Content-type", "application/json")
                .baseUri(Constants.BASE_URL);
    }


    public ValidatableResponse stepCreatUser(UserJson userJson){
        return requestSpecification()
                .body(userJson)
                .when()
                .post(Constants.API_POST_CREATING_USER)
                .then();
    }



    public void deleteUser(String accessToken){
        requestSpecification()
                .auth().oauth2(accessToken)
                .delete(Constants.API_PATH_DELETE_USER)
                .then();
    }


    public ValidatableResponse stepLoginUser(UserJson userJson){
        return requestSpecification()
                .body(userJson)
                .post(Constants.API_POST_LOGIN_USER)
                .then();
    }

    public void checkUserExists(UserJson userLog){
        ValidatableResponse response = requestSpecification()
                .body(userLog)
                .post(Constants.API_POST_LOGIN_USER)
                .then();
        if (response.extract().statusCode() == SC_OK){
            String token = response.extract().path("accessToken");
            token = StringUtils.substringAfter(token, " ");
            deleteUser(token);
        }
    }

}
