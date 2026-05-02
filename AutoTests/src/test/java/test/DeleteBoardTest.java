package test;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import static org.junit.Assert.assertTrue;

/**
 * Тест удаления доски.
 * Наследуется от AuthBase, так как требует авторизации.
 */

public class DeleteBoardTest extends AuthBase{
    @Test
    public void testDeleteBoard() throws InterruptedException {
        app.board().deleteBoard();
        WebDriverWait wait = new WebDriverWait(app.getDriver(), Duration.ofSeconds(10));
        boolean noBoards = wait.until(driver ->
                driver.findElements(By.cssSelector("[data-test-id='boards-list'] [data-testid='board']")).isEmpty()
        );
        assertTrue( "Ожидалось, что доски будут удалены, но они остались.",noBoards);
    }
}
