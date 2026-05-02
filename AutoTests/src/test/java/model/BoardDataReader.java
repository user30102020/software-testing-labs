package model;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import java.io.File;
import java.util.List;

/**
 * Класс для чтения данных досок из XML файла.
 * Использует JAXB для десериализации в объекты BoardData.
 */

public class BoardDataReader {
    public static List<BoardData> readBoardData() throws Exception {
        File file = new File("data/boards.xml");
        if (!file.exists()) {
            throw new IllegalStateException("Файл data/boards.xml не найден");
        }
        JAXBContext context = JAXBContext.newInstance(BoardDataList.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();
        BoardDataList dataList = (BoardDataList) unmarshaller.unmarshal(file);
        return dataList.getBoards();
    }
}
