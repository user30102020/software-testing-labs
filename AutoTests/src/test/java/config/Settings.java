package config;

import org.w3c.dom.Document;
import org.w3c.dom.Node;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

/**
 * Класс для работы с настройками приложения.
 * Загружает данные из XML файла: URL, логин, пароль и путь к файлу.
 * Все свойства статические для глобального доступа в тестах.
 */
public class Settings {

    private static String baseUrl;
    private static String login;
    private static String password;
    private static String filePath;
    private static Document document;
    private static String boardUrl;

    static {
        try {
            // Загружаем изначальный файл, чтобы прочитать путь к самому XML
            File initialFile = new File("src/test/java/config/settings.xml");
            if (!initialFile.exists()) {
                throw new RuntimeException("Settings file not found: " + initialFile.getAbsolutePath());
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            document = builder.parse(initialFile);
            document.getDocumentElement().normalize();

            // Берем путь к файлу из тега FilePath
            Node fpNode = document.getElementsByTagName("FilePath").item(0);
            filePath = (fpNode != null && !fpNode.getTextContent().trim().isEmpty()) ?
                    fpNode.getTextContent().trim() : initialFile.getAbsolutePath();

        } catch (Exception e) {
            throw new RuntimeException("Failed to load settings: " + e.getMessage(), e);
        }
    }

    public static String getBaseUrl() {
        if (baseUrl == null) baseUrl = getTag("BaseUrl");
        return baseUrl;
    }

    public static String getLogin() {
        if (login == null) login = getTag("Login");
        return login;
    }

    public static String getPassword() {
        if (password == null) password = getTag("Password");
        return password;
    }

    public static String getBoardUrl() {
        if (boardUrl == null) boardUrl = getTag("BoardUrl");
        return boardUrl;
    }

    private static String getTag(String tag) {
        Node node = document.getElementsByTagName(tag).item(0);
        return node != null ? node.getTextContent().trim() : "";
    }
}
