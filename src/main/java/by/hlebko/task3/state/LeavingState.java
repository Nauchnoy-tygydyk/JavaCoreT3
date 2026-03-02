package by.hlebko.task3.state;

import by.hlebko.task3.entity.Car;
import by.hlebko.task3.singleton.Parking;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LeavingState implements CarState {
  private static final Logger logger = LogManager.getLogger(LeavingState.class);

  @Override
  public void handle(Car car) {
    logger.info("Автомобиль {} выезжает с парковки.", car.getCarId());

    Parking.getInstance().releaseSlot();

    car.setState(new FinishedState());
  }
}