package webtest.step.pageobjects.models;

public class Constants {

    public static final String BASE_URL = "https://stellarburgers.education-services.ru/";
    public static final String URL_LOGIN = BASE_URL + "login";
    public static final String URL_REGISTER = BASE_URL + "register";

    public static final String API_POST_CREATING_USER = "/api/auth/register";
    public static final String API_PATH_DELETE_USER ="/api/auth/user";
    public static final String API_POST_LOGIN_USER = "/api/auth/login";
    public static final String API_GET_ORDERS_ALL = "/api/orders/all";
    public static final String API_GET_ORDERS_USER = "/api/orders";
    public static final String API_GET_INGREDIENTS = "/api/ingredients";
}
