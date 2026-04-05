package by.egor.kick_task3.state;

import by.egor.kick_task3.entity.Car;

public interface CarState {
  void next(Car car);
}
