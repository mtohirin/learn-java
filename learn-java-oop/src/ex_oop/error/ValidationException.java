package ex_oop.error;

public class ValidationException extends Throwable {
    public ValidationException(String message){
        super(message);
    }
}
