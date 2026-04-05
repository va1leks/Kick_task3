package by.egor.kick_task3.state.impl;

import by.egor.kick_task3.entity.Car;
import by.egor.kick_task3.state.CarState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.TimeUnit;

public class ParkingState implements CarState {

  private final static Logger log = LogManager.getLogger(ParkingState.class);

  @Override
  public void next(Car car) {
    log.info("Автомобиль {} припарковался.", car.getId());
    try {
      TimeUnit.SECONDS.sleep(2);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
    car.setState(new LeavingState());
  }
}
