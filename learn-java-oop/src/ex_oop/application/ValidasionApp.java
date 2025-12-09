package ex_oop.application;

import ex_oop.error.ValidationException;
import ex_oop.data.LoginRequest;
import ex_oop.util.ValidationUtil;

public class ValidasionApp {
    static void main() {
        LoginRequest loginRequest = new LoginRequest(null,null);
        try {
           ValidationUtil.validate(loginRequest);
            System.out.println("Data Valid");
        } catch (ValidationException | NullPointerException exception) {
            System.out.println("Data tidak valid : " + exception.getMessage());
        } finally {
            System.out.println("Selalu di eksekusi");
        }

        LoginRequest loginRequest2 = new LoginRequest(null,null);
        ValidationUtil.validateRuntime(loginRequest2);
        System.out.println("Sukses");

    }
}
