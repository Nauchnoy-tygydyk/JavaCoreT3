package by.hlebko.task3.state;

import by.hlebko.task3.entity.Car;

public interface CarState {
  void handle(Car car);
}