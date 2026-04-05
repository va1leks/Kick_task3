package by.egor.kick_task3.exception;

public class ParkingException extends Exception {

  public ParkingException(){
    super();
  }

  public ParkingException(String message) {
    super(message);
  }

  public ParkingException(String message, Throwable cause) {
    super(message, cause);
  }

  public ParkingException(Throwable cause) {
    super(cause);
  }
}
