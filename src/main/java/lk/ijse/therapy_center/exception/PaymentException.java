package lk.ijse.therapy_center.exception;


public class PaymentException extends RuntimeException  {
    public PaymentException(String message) {
        super("Payment Exception: " + message);
    }
}
