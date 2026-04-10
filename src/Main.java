import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    // Создаем StringBuilder для сохранения лога
    static final StringBuilder log = new StringBuilder();

    public static void main(String[] args) {
        
        List<String>directories = new ArrayList<>(List.of(
                "C:/Games",
                "C:/Games/res",
                "C:/Games/src",
                "C:/Games/savegames",
                "C:/Games/temp",
                "C:/Games/test",
                "C:/Games/main",
                "C:/Games/drawable",
                "C:/Games/vectors",
                "C:/Games/icons"

        )

        );


        // 1. Создаем основные директории в папке Games
        for (String directory: directories){
            createDirectory(directory,log);
        }

        // 5. В директории temp создаем файл temp.txt
        createFile("C:\\Games\\temp\\temp.txt", log);

        // 6. Записываем лог в файл temp.txt
        writeLogToFile("C:\\Games\\temp\\temp.txt", log);

        System.out.println(log.toString());
    }


    private static void createDirectory(String path, StringBuilder log) {
        File dir = new File(path);
        log.append("Создание директории ").append(dir.getPath()).append(": ");
        if (dir.mkdir()) {
            log.append("успешно\n");
        } else {
            log.append("не удалось (возможно уже существует)\n");
        }
    }


    private static void createFile(String path, StringBuilder log) {
        File file = new File(path);
        log.append("Создание файла ").append(file.getPath()).append(": ");
        try {
            if (file.createNewFile()) {
                log.append("успешно\n");
            } else {
                log.append("не удалось (возможно уже существует)\n");
            }
        } catch (IOException e) {
            log.append("ошибка: ").append(e.getMessage()).append("\n");
        }
    }


    private static void writeLogToFile(String filePath, StringBuilder log) {
        File tempTxt = new File(filePath);
        try (FileWriter writer = new FileWriter(tempTxt)) {
            writer.write(log.toString());
            System.out.println("Лог успешно записан в файл");
        } catch (IOException e) {
            System.out.println("Ошибка при записи лога: " + e.getMessage());
        }
    }
}
