package by.hlebko.task3.state;

import by.hlebko.task3.entity.Car;
import by.hlebko.task3.singleton.Parking;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SearchingState implements CarState {
  private static final Logger logger = LogManager.getLogger(SearchingState.class);

  @Override
  public void handle(Car car) {
    logger.info("Автомобиль {} ожидает свободное место.", car.getCarId());
    try {
      Parking.getInstance().acquireSlot();

      logger.info("Автомобиль {} въехал на парковку.", car.getCarId());
      car.setState(new ParkedState());
    } catch (InterruptedException e) {
      logger.error("Ожидание автомобиля {} было прервано", car.getCarId());
      Thread.currentThread().interrupt();
    }
  }
}