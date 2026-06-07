package lk.ijse.therapy_center.exception;

public class TherapySessionException extends RuntimeException {
    public TherapySessionException(String message) {
        super("Therapy Session Exception: " + message);
    }
}



