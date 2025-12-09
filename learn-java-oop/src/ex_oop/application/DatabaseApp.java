package ex_oop.application;

import ex_oop.error.DatabaseError;

public class DatabaseApp {
    static void main() {
        connectDatabase(null,"rahasia");
        System.out.println("Sukses");
    }
    public static void connectDatabase(String username,String password){
        if (username == null || password == null){
            throw new DatabaseError("Tidak bisa konek ke database");
        }
    }
}
