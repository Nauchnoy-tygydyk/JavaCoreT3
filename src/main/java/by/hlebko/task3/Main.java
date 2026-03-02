package by.hlebko.task3; // Проверьте, чтобы пакет соответствовал вашей структуре

import by.hlebko.task3.entity.Car;
import by.hlebko.task3.reader.Reader;
import by.hlebko.task3.singleton.Parking;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class Main {
  private static final Logger logger = LogManager.getLogger(Main.class);

  public static void main(String[] args) {
    logger.info("Приложение 'Парковка' запускается...");

    List<String> carIds = Reader.readCarIds();

    if (carIds == null || carIds.isEmpty()) {
      logger.error("Список автомобилей пуст. Проверьте файл src/main/resources/data.txt");
      return;
    }

    Parking parking = Parking.getInstance();
    logger.info("Система готова. Количество машин для запуска: {}", carIds.size());

    List<Car> carTasks = new ArrayList<>();
    for (String id : carIds) {
      carTasks.add(new Car(id));
    }

    ExecutorService executor = Executors.newFixedThreadPool(carTasks.size());

    try {
      logger.info("Отправляем автомобили на парковку...");

      List<Future<String>> results = executor.invokeAll(carTasks);

      for (Future<String> result : results) {
        logger.info("Результат потока: {}", result.get());
      }

    } catch (Exception e) {
      logger.error("Произошла ошибка во время работы потоков: ", e);
      Thread.currentThread().interrupt();
    }

    finally {
      executor.shutdown();
      try {
        if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
          executor.shutdownNow();
        }
      } catch (InterruptedException e) {
        executor.shutdownNow();
      }
      logger.info("Работа приложения завершена. Все автомобили обработаны.");
    }
  }
}