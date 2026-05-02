package test;

import model.BoardData;
import model.BoardDataReader;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.Assert.assertEquals;

/**
 * Тест переименования досок.
 * Использует данные из XML файла (BoardDataReader).
 * Наследуется от AuthBase, так как требуется авторизация.
 */

public class RenameBoardTest extends AuthBase{
    private List<BoardData> boardDataList;

    @Before
    public void setUp1() throws Exception {
        boardDataList = BoardDataReader.readBoardData();
    }

    @Test
    public void testBoardRenameFromXml() throws InterruptedException {
        for (BoardData board : boardDataList) {
            app.board().createNewBoard();
            app.board().renameBoard(board.getName());
            app.goTo().openBoardPage();
            WebDriverWait wait = new WebDriverWait(app.getDriver(), Duration.ofSeconds(10));
            WebElement boardName = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h3[contains(text(), 'Board-')]")));
            String actualName = boardName.getText();
            assertEquals(board.getName(), actualName);
        }
        Thread.sleep(5000);
    }
}
