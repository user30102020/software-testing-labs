package model;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.List;

/**
 * Модель для списка досок.
 * Используется для десериализации коллекции BoardData из XML.
 */

@XmlRootElement(name = "Boards")
public class BoardDataList {
    private List<BoardData> boards;

    @XmlElement(name = "BoardData")
    public List<BoardData> getBoards() {
        return boards;
    }

    public void setBoards(List<BoardData> boards) {
        this.boards = boards;
    }
}
