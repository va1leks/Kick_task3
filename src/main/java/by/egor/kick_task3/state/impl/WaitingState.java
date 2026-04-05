package by.egor.kick_task3.state.impl;

import by.egor.kick_task3.entity.Car;
import by.egor.kick_task3.state.CarState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class WaitingState implements CarState {

  private final static Logger log = LogManager.getLogger(WaitingState.class);

  @Override
  public void next(Car car) {
    log.info("Автомобиль {} ожидает место...", car.getId());
    car.getParkingLot().acquireSpot();
    car.setState(new ParkingState());
  }
}
