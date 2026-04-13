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
        //В папке Games создайте несколько директорий: src, res, savegames, temp
                "C:/Games/res",
                "C:/Games/src",
                "C:/Games/savegames",
                "C:/Games/temp",
//В каталоге src создайте две директории: main, test.
                "C:/Games/src/test",
                "C:/Games/src/main",
  //В каталог res создайте три директории: drawables, vectors, icons.

                "C:/Games/res/drawable",
                "C:/Games/res/vectors",
                "C:/Games/res/icons"

        )

        );


        // Создаем основные директории в папке Games
        for (String directory: directories){
            createDirectory(directory,log);
        }

        //  В директории temp создаем файл temp.txt
        createFile("C:\\Games\\temp\\temp.txt", log);

        //В подкаталоге main создайте два файла: Main.java, Utils.java.
        createFile("C:\\Games\\src\\main\\Main.java", log);
        createFile("C:\\Games\\src\\main\\Utils.java", log);

        //  Записываем лог в файл temp.txt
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

