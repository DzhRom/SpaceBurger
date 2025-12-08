package apitest.pogo.ingredients.deserialization;

import java.util.Arrays;

public class Ingredients {
    private String success;
    private Data[] data;

    public void setData(Data[] data) {
        this.data = data;
    }

    public void setSuccess(String success) {
        this.success = success;
    }



    public Data[] getData() {
        return data;
    }

    public String getSuccess() {
        return success;
    }

    public Ingredients() {}
    public Ingredients(String success, Data[] data) {
        this.success = success;
        this.data = data;
    }

    @Override
    public String toString() {
        return "\nsuccess: " + success + "\ndata: " + Arrays.toString(data);
    }

// //*[text()='Флюоресцентная булка R2-D3']/..//*[@class='BurgerIngredient_ingredient__price__3p5Rm text text_type_digits-default mb-1 mt-1']
}
