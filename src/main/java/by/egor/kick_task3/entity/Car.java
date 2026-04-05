package by.egor.kick_task3.entity;

import by.egor.kick_task3.service.ParkingLot;
import by.egor.kick_task3.state.CarState;
import by.egor.kick_task3.state.impl.WaitingState;

import java.util.concurrent.Callable;
public class Car implements Callable<Boolean> {
  private final int id;
  private final ParkingLot parkingLot;
  private CarState state;

  public Car(int id, ParkingLot parkingLot) {
    this.id = id;
    this.parkingLot = parkingLot;
    this.state = new WaitingState();
  }

  public int getId() { return id; }
  public ParkingLot getParkingLot() { return parkingLot; }
  public void setState(CarState state) { this.state = state; }

  @Override
  public Boolean call() {
    while (state != null) {
      state.next(this);
    }
    return true;
  }
}