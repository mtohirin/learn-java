package ex_oop.application;

import com.sun.security.jgss.GSSUtil;
import ex_oop.data.HelloWord;

public class HelloWordApp {
    static void main() {

        HelloWord english = new HelloWord() {

            public void sayHello() {
                System.out.println("Hello");
            }
            public void sayHello(String name) {
                System.out.println("Hello " + name);
            }
        };

        HelloWord indonesia = new HelloWord() {

            public void sayHello() {
                System.out.println("Hello");
            }
            public void sayHello(String name) {
                System.out.println("Hello " + name);
            }
        };
        english.sayHello();
        english.sayHello("Irin");
        indonesia.sayHello();
        indonesia.sayHello("Irin");
    }
}
