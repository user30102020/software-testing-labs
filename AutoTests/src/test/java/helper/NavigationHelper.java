package helper;

import manager.AppManager;

/**
 * Класс для навигации по страницам приложения.
 */

public class NavigationHelper extends HelperBase {
    public NavigationHelper(AppManager manager) {
        super(manager);
    }

    public void openHomePage() throws InterruptedException {
        driver.get(config.Settings.getBaseUrl());
        Thread.sleep(100);
    }
    public void openBoardPage() {
        driver.get(config.Settings.getBoardUrl());
    }

}
