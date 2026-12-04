import api.User;
import api.UserApiClient;
import com.github.javafaker.Faker;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import org.junit.After;
import org.junit.Test;
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.RegisterPage;

import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTest {

    private final Faker faker = new Faker();
    private final UserApiClient userApiClient = new UserApiClient();
    private String registeredEmail;
    private String registeredPassword;

    @After
    public void cleanUpUser() {
        if (registeredEmail != null && registeredPassword != null) {
            ValidatableResponse loginResp = userApiClient.loginUser(new User(registeredEmail, registeredPassword, ""));
            String token = loginResp.extract().path("accessToken");
            if (token != null) {
                userApiClient.deleteUser(token);
            }
        }
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    public void successfulRegistrationTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        registeredEmail = faker.internet().emailAddress();
        registeredPassword = faker.internet().password(6, 12);
        String name = faker.name().firstName();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register(name, registeredEmail, registeredPassword);

        assertTrue("После успешной регистрации должна открыться страница входа",
                loginPage.isLoginHeaderDisplayed());
    }

    @Test
    @DisplayName("Ошибка при регистрации с паролем меньше 6 символов")
    public void registrationWithShortPasswordShowsErrorTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register(
                faker.name().firstName(),
                faker.internet().emailAddress(),
                "12345"
        );

        assertTrue("Должна отобразиться ошибка 'Некорректный пароль'",
                registerPage.isIncorrectPasswordErrorDisplayed());
    }
}
