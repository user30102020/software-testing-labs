package helper;

import manager.AppManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Класс для работы с досками: создание, удаление, переименование.
 * Использует универсальные wait методы из HelperBase.
 */

public class BoardHelper extends HelperBase {
    private Map<String, Object> vars = new HashMap<>();

    public BoardHelper(AppManager manager) {
        super(manager);
    }

    public void createNewBoard() {
        vars.put("window_handles", driver.getWindowHandles());
        waitForClickable(By.cssSelector(".dZdrFp > .sc-fbKhjd"), 30).click(); // увеличен таймаут
        vars.put("win9561", waitForNewWindow(10));
        driver.switchTo().window(vars.get("win9561").toString());

        waitForClickable(By.cssSelector(".ayvSg > svg"), 30).click();
        waitForClickable(By.cssSelector(".sc-WLLlu:nth-child(1) > .sc-cNHqoj:nth-child(1)"), 10).click();

        Actions builder = new Actions(driver);
        builder.moveToElement(waitForVisibility(By.cssSelector(".bhqwdD"), 20)).perform();
        builder.moveToElement(waitForVisibility(By.tagName("body"), 20), 0, 0).perform();
    }

    public void deleteBoard() {
        waitForClickable(By.cssSelector(".sc-dPZUQH > svg"), 10).click();
        waitForClickable(By.cssSelector(".eKOEHp"), 10).click();
        waitForClickable(By.cssSelector(".cvwxxO"), 10).click();
    }

    public void renameBoard(String newName) {
        waitForClickable(By.cssSelector(".sc-gvZAcH"), 10).click();
        waitForClickable(By.cssSelector(".sc-cqooZr"), 10).click();
        WebElement input = waitForVisibility(By.name("title"), 10);
        input.clear();
        input.sendKeys(newName);
        waitForClickable(By.cssSelector(".cJJKeB:nth-child(2)"), 10).click();
    }

    private String waitForNewWindow(int timeoutSeconds) {
        return waitForCondition(driver -> {
            Set<String> whNow = driver.getWindowHandles();
            Set<String> whThen = (Set<String>) vars.get("window_handles");
            whNow.removeAll(whThen);
            return whNow.size() > 0 ? whNow.iterator().next() : null;
        }, timeoutSeconds);
    }



}
