package test;

import org.junit.Test;
import org.openqa.selenium.By;

import static org.junit.Assert.assertTrue;

/**
 * Тест создания новой доски.
 * Наследуется от AuthBase, так как требует авторизации.
 */

public class CreateBoardTest extends AuthBase {
    @Test
    public void testCreateBoard() throws InterruptedException {
        app.board().createNewBoard();
        boolean isBoardVisible = !app.getDriver().findElements(By.cssSelector("article[data-testid='board']")).isEmpty();
        assertTrue("Ожидался хотя бы один элемент <article data-testid='board'>", isBoardVisible);
    }
}
