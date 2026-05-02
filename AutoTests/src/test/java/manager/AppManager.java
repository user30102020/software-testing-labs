package manager;

import helper.BoardHelper;
import helper.LoginHelper;
import helper.NavigationHelper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * Главный менеджер приложения.
 * Инициализирует драйвер, хелперы и управляет жизненным циклом браузера.
 * Реализован Singleton для работы всех тестов в одном окне.
 */

public class AppManager {
    private final WebDriver driver;
    private final LoginHelper loginHelper;
    private final NavigationHelper navigationHelper;
    private final BoardHelper boardHelper;
    private static ThreadLocal<AppManager> app = new ThreadLocal<>();

    public static AppManager getInstance() {
        if (app.get() == null) {
            AppManager newInstance = new AppManager();
            app.set(newInstance);
        }
        return app.get();
    }

    private AppManager() {
        driver = new FirefoxDriver();
        loginHelper = new LoginHelper(this);
        navigationHelper = new NavigationHelper(this);
        boardHelper = new BoardHelper(this);
    }

    public WebDriver getDriver() {
        return driver;
    }

    public LoginHelper login() {
        return loginHelper;
    }

    public NavigationHelper goTo() {
        return navigationHelper;
    }

    public BoardHelper board() {
        return boardHelper;
    }

    public void stop() {
        if (driver != null) {
            driver.quit();
        }
    }
}
