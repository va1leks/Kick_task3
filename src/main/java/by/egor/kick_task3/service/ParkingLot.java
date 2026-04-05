package by.egor.kick_task3.service;


import java.util.concurrent.Semaphore;

public class ParkingLot {
  private final Semaphore semaphore;
  private static int capacity;

  private ParkingLot(int spots) {
    this.semaphore = new Semaphore(spots, true);
  }

  private static class Holder {
    private static final ParkingLot INSTANCE = new ParkingLot(capacity);
  }

  public static void setCapacity(int cap) {
    capacity = cap;
  }

  public static ParkingLot getInstance() {
    return Holder.INSTANCE;
  }

  public void acquireSpot() {
    try {
      semaphore.acquire();
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

  public void releaseSpot() {
    semaphore.release();
  }
}