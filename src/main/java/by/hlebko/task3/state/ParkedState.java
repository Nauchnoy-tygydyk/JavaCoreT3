package by.hlebko.task3.state;

import by.hlebko.task3.entity.Car;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.concurrent.TimeUnit;

public class ParkedState implements CarState {
  private static final Logger logger = LogManager.getLogger(ParkedState.class);

  @Override
  public void handle(Car car) {
    logger.info("Автомобиль {} успешно припаркован.", car.getCarId());
    try {
      TimeUnit.SECONDS.sleep(2);
    } catch (InterruptedException e) {
      logger.error("Сон автомобиля {} на парковке прерван", car.getCarId());
      Thread.currentThread().interrupt();
    }
    car.setState(new LeavingState());
  }
}