package by.hlebko.task3.entity;

import by.hlebko.task3.state.CarState;
import by.hlebko.task3.state.SearchingState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.Callable;

public class Car implements Callable<String> {
  private static final Logger logger = LogManager.getLogger(Car.class);

  private final String carId;
  private CarState currentState;
  private boolean isFinished = false;

  public Car(String carId) {
    this.carId = carId;
    this.currentState = new SearchingState();
  }

  public void setState(CarState state) {
    this.currentState = state;
  }

  public void setFinished(boolean finished) {
    this.isFinished = finished;
  }

  public String getCarId() {
    return carId;
  }

  @Override
  public String call() throws Exception {
    logger.info("Автомобиль {} начал движение.", carId);

    while (!isFinished) {
      currentState.handle(this);
    }

    return "Автомобиль " + carId + " полностью завершил цикл.";
  }
}