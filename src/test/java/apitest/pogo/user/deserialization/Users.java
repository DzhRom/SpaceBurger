package apitest.pogo.user.deserialization;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Users {
    private String success;
    private User user;
    private String accessToken;
    private String refreshToken;

    public Users(String success, User user, String accessToken, String refreshToken){
        this.success = success;
        this.user = user;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }


}
