package org.example;

import jakarta.xml.bind.annotation.XmlElement;

/**
 * Модель данных одной доски для генерации XML.
 * Используется JAXB для сериализации/десериализации.
 */

public class BoardData {
    private String name;

    public BoardData() { }

    public BoardData(String name) {
        this.name = name;
    }
    @XmlElement(name = "Name")
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}