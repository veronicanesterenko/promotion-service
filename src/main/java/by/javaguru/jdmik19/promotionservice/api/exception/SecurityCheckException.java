package by.javaguru.jdmik19.promotionservice.api.exception;

public class SecurityCheckException extends RuntimeException {
    public SecurityCheckException(String message, Exception exception) {
        super(message, exception);
    }
}
