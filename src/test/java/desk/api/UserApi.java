package desk.api;

import com.codeborne.selenide.Configuration;
import com.google.gson.Gson;
import desk.model.User;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.response.Response;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserApi {
    private final Gson gson = new Gson();
    private final String signupPath = System.getProperty("desk.signup.path", "/api/signup");

    public void register(User user) {
        String body = gson.toJson(Map.of("email", user.getEmail(),
                "password", user.getPassword(), "submitPassword", user.getPassword()));
        Response response = given()
                .baseUri(System.getProperty("desk.api.baseUrl", Configuration.baseUrl))
                .config(RestAssuredConfig.config().httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", 10000)
                        .setParam("http.socket.timeout", 15000)
                        .setParam("http.connection-manager.timeout", 10000L)))
                .contentType(JSON).body(body)
                .when().post(signupPath);
        int status = response.statusCode();
        assertTrue(status == 200 || status == 201,
                "Регистрация через API: ожидался HTTP 200 или 201, получен " + status);
    }
}
