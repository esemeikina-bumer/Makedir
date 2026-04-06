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
        File srcDir = new File(basePath + "\\src");
        log.append("Создание директории ").append(srcDir.getPath()).append(": ");
        if (srcDir.mkdir()) {
            log.append("успешно\n");
        } else {
            log.append("не удалось (возможно уже существует)\n");
        }

        File resDir = new File(basePath + "\\res");
        log.append("Создание директории ").append(resDir.getPath()).append(": ");
        if (resDir.mkdir()) {
            log.append("успешно\n");
        } else {
            log.append("не удалось (возможно уже существует)\n");
        }

        File savegamesDir = new File(basePath + "\\savegames");
        log.append("Создание директории ").append(savegamesDir.getPath()).append(": ");
        if (savegamesDir.mkdir()) {
            log.append("успешно\n");
        } else {
            log.append("не удалось (возможно уже существует)\n");
        }

        File tempDir = new File(basePath + "\\temp");
        log.append("Создание директории ").append(tempDir.getPath()).append(": ");
        if (tempDir.mkdir()) {
            log.append("успешно\n");
        } else {
            log.append("не удалось (возможно уже существует)\n");
        }

        // 2. В каталоге src создаем две директории: main, test
        File mainDir = new File(basePath + "\\src\\main");
        log.append("Создание директории ").append(mainDir.getPath()).append(": ");
        if (mainDir.mkdir()) {
            log.append("успешно\n");
        } else {
            log.append("не удалось (возможно уже существует)\n");
        }

        File testDir = new File(basePath + "\\src\\test");
        log.append("Создание директории ").append(testDir.getPath()).append(": ");
        if (testDir.mkdir()) {
            log.append("успешно\n");
        } else {
            log.append("не удалось (возможно уже существует)\n");
        }

        // 3. В каталог res создаем три директории: drawables, vectors, icons
        File drawablesDir = new File(basePath + "\\res\\drawables");
        log.append("Создание директории ").append(drawablesDir.getPath()).append(": ");
        if (drawablesDir.mkdir()) {
            log.append("успешно\n");
        } else {
            log.append("не удалось (возможно уже существует)\n");
        }

        File vectorsDir = new File(basePath + "\\res\\vectors");
        log.append("Создание директории ").append(vectorsDir.getPath()).append(": ");
        if (vectorsDir.mkdir()) {
            log.append("успешно\n");
        } else {
            log.append("не удалось (возможно уже существует)\n");
        }

        File iconsDir = new File(basePath + "\\res\\icons");
        log.append("Создание директории ").append(iconsDir.getPath()).append(": ");
        if (iconsDir.mkdir()) {
            log.append("успешно\n");
        } else {
            log.append("не удалось (возможно уже существует)\n");
        }

        // 4. В подкаталоге main создаем два файла: Main.java, Utils.java
        File mainJava = new File(basePath + "\\src\\main\\Main.java");
        log.append("Создание файла ").append(mainJava.getPath()).append(": ");
        try {
            if (mainJava.createNewFile()) {
                log.append("успешно\n");
            } else {
                log.append("не удалось (возможно уже существует)\n");
            }
        } catch (IOException e) {
            log.append("ошибка: ").append(e.getMessage()).append("\n");
        }

        File utilsJava = new File(basePath + "\\src\\main\\Utils.java");
        log.append("Создание файла ").append(utilsJava.getPath()).append(": ");
        try {
            if (utilsJava.createNewFile()) {
                log.append("успешно\n");
            } else {
                log.append("не удалось (возможно уже существует)\n");
            }
        } catch (IOException e) {
            log.append("ошибка: ").append(e.getMessage()).append("\n");
        }

        // 5. В директории temp создаем файл temp.txt
        File tempTxt = new File(basePath + "\\temp\\temp.txt");
        log.append("Создание файла ").append(tempTxt.getPath()).append(": ");
        try {
            if (tempTxt.createNewFile()) {
                log.append("успешно\n");
            } else {
                log.append("не удалось (возможно уже существует)\n");
            }
        } catch (IOException e) {
            log.append("ошибка: ").append(e.getMessage()).append("\n");
        }

        // 6. Записываем лог в файл temp.txt
        try (FileWriter writer = new FileWriter(tempTxt)) {
            writer.write(log.toString());
            System.out.println("Лог успешно записан в файл");
        } catch (IOException e) {
            System.out.println("Ошибка при записи лога: " + e.getMessage());
        }

       System.out.println(log.toString());
    }
}