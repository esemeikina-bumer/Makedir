import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        // Базовый путь к Games
        String basePath = "C:\\Games";

        // Создаем StringBuilder для сохранения лога
        StringBuilder log = new StringBuilder();

        // 1. Создаем основные директории в папке Games
        createDirectory(basePath + "\\src", log);
        createDirectory(basePath + "\\res", log);
        createDirectory(basePath + "\\savegames", log);
        createDirectory(basePath + "\\temp", log);

        // 2. В каталоге src создаем две директории: main, test
        createDirectory(basePath + "\\src\\main", log);
        createDirectory(basePath + "\\src\\test", log);

        // 3. В каталог res создаем три директории: drawables, vectors, icons
        createDirectory(basePath + "\\res\\drawables", log);
        createDirectory(basePath + "\\res\\vectors", log);
        createDirectory(basePath + "\\res\\icons", log);

        // 4. В подкаталоге main создаем два файла: Main.java, Utils.java
        createFile(basePath + "\\src\\main\\Main.java", log);
        createFile(basePath + "\\src\\main\\Utils.java", log);

        // 5. В директории temp создаем файл temp.txt
        createFile(basePath + "\\temp\\temp.txt", log);

        // 6. Записываем лог в файл temp.txt
        writeLogToFile(basePath + "\\temp\\temp.txt", log);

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
