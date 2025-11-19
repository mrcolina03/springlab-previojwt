package espe.edu.ec.springlabpreviojwt.web.advice;

public class ConflictException extends RuntimeException {
  public ConflictException(String message) {
    super(message);
  }
}
