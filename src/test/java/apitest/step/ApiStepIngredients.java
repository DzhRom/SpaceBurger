package apitest.step;

import apitest.pogo.ingredients.deserialization.Data;
import apitest.pogo.ingredients.deserialization.Ingredients;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import webtest.step.pageobjects.models.Constants;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ApiStepIngredients {
    private ValidatableResponse response;

    public RequestSpecification spec (){
        return given()
                .header("Content-Type", "application/json")
                .baseUri(Constants.BASE_URL);
    }

    public Ingredients getIngredients(){
        return spec()
                .when()
                .get(Constants.API_GET_INGREDIENTS)
                .then()
                .extract().response().as(Ingredients.class);
    }

    public Boolean isId(int index){
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return data[index].get_id() != null;
    }
    public Boolean isName(int index){
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return data[index].getName() != null;
    }
    public Boolean isType(int index){
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return data[index].getType() != null;
    }
    public Boolean isProteins(int index){
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return String.valueOf(data[index].getProteins()) != null;
    }
    public Boolean isFat(int index){
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return String.valueOf(data[index].getFat()) != null;
    }
    public Boolean isCarbohydrates(int index){
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return String.valueOf(data[index].getCarbohydrate()) != null;
    }
    public Boolean isCalories(int index) {
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return String.valueOf(data[index].getCalories()) != null;
    }
    public Boolean isPrice(int index) {
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return String.valueOf(data[index].getPrice()) != null;
    }
    public Boolean isImage(int index) {
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return data[index].getImage() != null;
    }
    public Boolean isImage_mobile(int index) {
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return data[index].getImage_mobile() != null;
    }
    public Boolean isImage_large(int index) {
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return data[index].getImage_large() != null;
    }
    public Boolean isV(int index) {
        Ingredients ingredients = getIngredients();
        Data[] data = ingredients.getData();
        return String.valueOf(data[index].get__v()) != null;
    }



}
