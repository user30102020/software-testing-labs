package helper;

import model.LoginData;
import manager.AppManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * Класс для работы с авторизацией пользователя.
 * Содержит методы логина, логаута и проверки статуса авторизации.
 * Реализует "умную" авторизацию для запуска всех тестов в одном окне.
 */

public class LoginHelper extends HelperBase {
    public LoginHelper(AppManager manager) {
        super(manager);
    }

    public void login(LoginData data)  {
        if (isLoggedIn()) {
            if (isLoggedIn(data.getUsername())) return;
            logout();
        }

        driver.manage().window().maximize();
        waitForVisibility(By.name("email"), 10).clear();
        waitForVisibility(By.name("password"), 10).clear();

        waitForVisibility(By.name("email"), 10).sendKeys(data.getUsername());
        waitForVisibility(By.name("password"), 10).sendKeys(data.getPassword());

        waitForClickable(By.cssSelector(".fnIuVr"), 10).click();
    }


    public boolean isLoggedIn() {
        try {
            WebElement avatar = waitForVisibility(By.cssSelector("[data-testid='profile-modal-avatar']"), 5);
            return avatar.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public boolean isLoggedIn(String username) {
         if (!isLoggedIn()) return false;

        try {
            WebElement emailElement = waitForVisibility(By.cssSelector("[data-testid='profile-email']"), 5);
            return emailElement.getText().equalsIgnoreCase(username);
        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        waitForClickable(By.cssSelector("[data-testid='profile-modal-avatar']"), 10).click();
        waitForClickable(By.cssSelector("li.sc-bkSUFG.eKOEHp"), 10).click();
    }

}
