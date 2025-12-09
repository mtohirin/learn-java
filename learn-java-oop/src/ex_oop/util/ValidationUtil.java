package ex_oop.util;

import ex_oop.error.BlankException;
import ex_oop.error.ValidationException;
import ex_oop.data.LoginRequest;

public class ValidationUtil {
    public static void validate (LoginRequest loginRequest)throws ValidationException, NullPointerException{
        if (loginRequest.username() == null){
            throw new NullPointerException("username is null");
        } else if (loginRequest.username().isBlank()){
            throw new ValidationException("username is blank");
        } else if (loginRequest.password() == null){
            throw new NullPointerException("password is null");
        } else if (loginRequest.password().isBlank()){
            throw new ValidationException("password is blank");
        }
    }
    public static void validateRuntime (LoginRequest loginRequest){
        if (loginRequest.username() == null){
            throw new NullPointerException("username is null");
        } else if (loginRequest.username().isBlank()){
            throw new BlankException("username is blank");
        } else if (loginRequest.password() == null){
            throw new NullPointerException("password is null");
        } else if (loginRequest.password().isBlank()){
            throw new BlankException("password is blank");
        }
    }


}
