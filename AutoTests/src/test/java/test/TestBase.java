package test;

import manager.AppManager;
import org.junit.Before;

/**
 * Базовый класс для всех тестов.
 * Инициализирует AppManager и открывает домашнюю страницу.
 */

public class TestBase {
    protected static AppManager app;

    @Before
    public void setUp() throws InterruptedException {
        app = AppManager.getInstance();
        app.goTo().openHomePage();
    }
}

