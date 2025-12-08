package apitest;

import apitest.pogo.order.deserialization.Order;
import apitest.pogo.order.deserialization.Orders;
import apitest.step.ApiOrderStep;
import io.restassured.response.ValidatableResponse;
import jdk.jfr.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TestOrders {
    private ApiOrderStep apiOrderStep;
    ValidatableResponse response;

    @BeforeEach
    public void setUp() {
        apiOrderStep = new ApiOrderStep();
    }

    @Description("Получить все заказы пользователей")
    @Test
    void getOrdersAll(){
        System.out.println(apiOrderStep.getAllOrders());
        assertNotNull(apiOrderStep.getAllOrders());
    }

    @Description("Проверка данных заказа")
    @Test
    void checkDataOrder(){
        Order order = apiOrderStep.getAllOrders();
        System.out.println(order.getTotalToday());
    }

    @Description("Проверка тела ответа на запрос сведений о заказе")
    @Test
    void testBodyFieldOrders(){
        Order order = apiOrderStep.getAllOrders();
        assertNotNull(order.getTotalToday());
        assertNotNull(order.getTotal());
        assertNotNull(order.getSuccess());
        Orders orders = order.getOrders()[0];
        assertNotNull(orders.get_id());
        assertNotNull(orders.getIngredients());
        assertNotNull(orders.getName());

    }


}
