package api;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    public static final String BASE_URI = "https://stellarburgers.education-services.ru";

    @Step("Создание пользователя через API")
    public ValidatableResponse createUser(User user) {
        return given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("/api/auth/register")
                .then();
    }

    @Step("Авторизация пользователя через API")
    public ValidatableResponse loginUser(User user) {
        return given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("/api/auth/login")
                .then();
    }

    @Step("Удаление пользователя через API")
    public ValidatableResponse deleteUser(String accessToken) {
        return given()
                .baseUri(BASE_URI)
                .header("Authorization", accessToken)
                .when()
                .delete("/api/auth/user")
                .then();
    }
}
