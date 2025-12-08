package apitest.pogo.order.deserialization;

import lombok.Getter;
import lombok.Setter;

import java.util.Arrays;

@Getter
@Setter
public class Order {
    private String success;
    private Orders[] orders;
    private int total;
    private int totalToday;

    public Order(){}

    public Order(String success, Orders[] orders, int total, int totalToday) {
        this.success = success;
        this.orders = orders;
        this.total = total;
        this.totalToday = totalToday;
    }
public int getTotal(){
        return total;
}

public int getTotalToday(){
        return totalToday;
}

public Orders[] getOrders(){
        return orders;
}

public String getSuccess(){
        return success;
}

    @Override
    public String toString() {
        return "\nsuccess:" + success + "\norders: " + Arrays.toString(orders) + "\ntotal:" + total + "\ntotalToday:" + totalToday;
    }
}
