package webtest.step.pageobjects.models;
import apitest.pogo.user.deserialization.UserJson;
import net.datafaker.Faker;

public class FakerUser {
    Faker faker = new Faker();

    public UserJson fakerUser() {
        return new UserJson(faker.name().firstName(), faker.internet().emailAddress(), faker.internet().password(6,8));
    }

}
