package by.hlebko.task3.state;

import by.hlebko.task3.entity.Car;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FinishedState implements CarState {
  private static final Logger logger = LogManager.getLogger(FinishedState.class);

  @Override
  public void handle(Car car) {
    logger.info("Автомобиль {} закончил свою работу.", car.getCarId());
    car.setFinished(true);
  }
}