package test;

import manager.AppManager;
import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/**
 * Сборка тестов для последовательного запуска.
 * После завершения тестов закрывает браузер.
 */

@RunWith(Suite.class)
@Suite.SuiteClasses({
        AuthTest.class,
        CreateBoardTest.class,
        DeleteBoardTest.class,
        RenameBoardTest.class
})
public class OrderTest {
    @AfterClass
    public static void tearDown() {
        AppManager.getInstance().stop();
    }
}