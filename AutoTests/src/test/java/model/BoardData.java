package model;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * Модель данных для одной доски.
 * Используется для чтения из XML файла через JAXB.
 */

@XmlRootElement(name = "BoardData")
public class BoardData {
    private String name;

    @XmlElement(name = "Name")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

