package helper;


import manager.AppManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Базовый класс для всех хелперов.
 * Содержит общие методы для работы с WebDriver.
 * Служит базой для всех действий в тестах (Login, Board, Navigation и т.д.).
 */

public class HelperBase {
    protected WebDriver driver;
    protected AppManager manager;

    public HelperBase(AppManager manager) {
        this.manager = manager;
        this.driver = manager.getDriver();
    }

    protected <T> T waitForCondition(ExpectedCondition<T> condition, int timeoutInSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(condition);
    }

    protected WebElement waitForVisibility(By locator, int timeoutInSeconds) {
        return waitForCondition(ExpectedConditions.visibilityOfElementLocated(locator), timeoutInSeconds);
    }

    protected WebElement waitForClickable(By locator, int timeoutInSeconds) {
        return waitForCondition(ExpectedConditions.elementToBeClickable(locator), timeoutInSeconds);
    }

}
