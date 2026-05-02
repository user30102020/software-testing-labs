package test;

import config.Settings;
import model.LoginData;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Тесты авторизации: проверка логина с валидными и невалидными данными.
 * Наследуется от AuthBase, чтобы использовать "умную" авторизацию.
 */

public class AuthTest extends AuthBase {
  @BeforeEach
  public void ensureLoggedOut() {
    if (app.login().isLoggedIn()) {
      app.login().logout();
    }
  }

  @Test
  public void loginWithValidData() throws InterruptedException {
    LoginData valid = new LoginData(Settings.getLogin(), Settings.getPassword());
    app.login().login(valid);
    assertTrue("Ожидалась успешная авторизация",app.login().isLoggedIn());
  }

  @Test
  public void loginWithInvalidData() {
    String invalidUsername = "invalid_" + Settings.getLogin();
    String invalidPassword = Settings.getPassword() + "wrong";
    LoginData invalid = new LoginData(invalidUsername, invalidPassword);
    app.login().login(invalid);
    assertFalse("Авторизация не должна была пройти с неверными данными",app.login().isLoggedIn());
  }
}
