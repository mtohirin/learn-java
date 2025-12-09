package ex_oop.application;

import ex_oop.data.LoginRequest;

public class RecordApp {
    static void main() {
        LoginRequest loginRequest = new LoginRequest("mtohirin","rahasia");
        System.out.println(loginRequest.username());
        System.out.println(loginRequest.password());
        System.out.println(loginRequest);
        System.out.println(new LoginRequest());
        System.out.println(new LoginRequest("mtohirin"));
        System.out.println(new LoginRequest("mtohirin","rahasia"));
    }
}
