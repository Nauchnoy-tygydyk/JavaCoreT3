package by.hlebko.task3.reader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

public class Reader {
  private static final Logger logger = LogManager.getLogger(Reader.class);
  private static final String FILE_PATH = "src/main/resources/data.txt";

  public static int readCapacity() {
    try {
      String firstLine = Files.readAllLines(Paths.get(FILE_PATH)).get(0);
      return Integer.parseInt(firstLine.trim());
    } catch (IOException | IndexOutOfBoundsException | NumberFormatException e) {
      logger.error("Ошибка чтения вместимости. Используем значение по умолчанию 3");
      return 3;
    }
  }

  public static List<String> readCarIds() {
    try {
      List<String> lines = Files.readAllLines(Paths.get("src/main/resources/data.txt"));

      if (lines.size() < 2) {
        logger.error("В файле data.txt должна быть минимум 2-я строка со списком машин!");
        return Collections.emptyList();
      }

      String secondLine = lines.get(1);
      return Arrays.stream(secondLine.split(","))
              .map(String::trim)
              .filter(s -> !s.isEmpty())
              .collect(Collectors.toList());
    } catch (IOException e) {
      logger.error("Файл src/main/resources/data.txt не найден! Проверьте путь.");
      return Collections.emptyList();
    }
  }
}