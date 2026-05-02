package org.example;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Класс для генерации списка досок и создания XML файла boards.xml.
 * Генерирует случайные названия досок и сохраняет их в папку data.
 */

@XmlRootElement(name = "Boards")
public class Boards {
    private final List<BoardData> boards = new ArrayList<>();
    @XmlElement(name = "BoardData")
    public List<BoardData> getBoards() {
        return boards;
    }
    public static void main(String[] args) throws Exception {
        Boards data = new Boards();

        int count = 2;
        Random rnd = new Random();
        for (int i = 0; i < count; i++) {
            String name = "Board-" + rnd.nextInt(1000000);
            data.boards.add(new BoardData(name));
        }
        JAXBContext context = JAXBContext.newInstance(Boards.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        File dir = new File("data");
        if (!dir.exists()) {
            if (!dir.mkdir()) {
                System.out.println("Не удалось создать папку data");
                return;
            }
        }

        File file = new File(dir, "boards.xml");
        marshaller.marshal(data,file);
        System.out.println("XML файл boards.xml создан.");
    }
}
