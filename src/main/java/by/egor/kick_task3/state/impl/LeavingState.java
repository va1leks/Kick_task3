package by.egor.kick_task3.state.impl;

import by.egor.kick_task3.entity.Car;
import by.egor.kick_task3.state.CarState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class LeavingState implements CarState {

  private final static Logger log = LogManager.getLogger(LeavingState.class);

  @Override
  public void next(Car car) {
    log.info("Автомобиль {} покидает парковку.", car.getId());
    car.getParkingLot().releaseSpot();
    car.setState(null);
  }
}
