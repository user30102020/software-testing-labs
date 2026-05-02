package test;

import config.Settings;
import model.LoginData;
import org.junit.jupiter.api.BeforeEach;

/**
 * Базовый класс для тестов, которые требуют предварительную авторизацию.
 */

public class AuthBase extends TestBase {
    @BeforeEach
    public void SetUpAuth() throws InterruptedException {
        app.goTo().openHomePage();
        LoginData valid = new LoginData(Settings.getLogin(), Settings.getPassword());
        app.login().login(valid);
    }
}
