package apitest.pogo.user.serilialization;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserJson {
    private String name;
    private String email;
    private String password;

    public UserJson(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public UserJson(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public String getPassword(){
        return password;
    }

    public UserJson() {}

}
