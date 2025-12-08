package apitest.step;

import apitest.pogo.order.deserialization.Order;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import webtest.step.pageobjects.models.Constants;

import static io.restassured.RestAssured.given;

public class ApiOrderStep {

    public static RequestSpecification spec(){
        return given()
                .header("Content-Type", "application/json")
                .baseUri(Constants.BASE_URL);
    }

    public ValidatableResponse getOrdersAll(){
        return spec()
                .when()
                .get(Constants.API_GET_ORDERS_ALL)
                .then();
    }

    public Order getAllOrders(){
        return getOrdersAll().extract().body().as(Order.class);
    }
}
