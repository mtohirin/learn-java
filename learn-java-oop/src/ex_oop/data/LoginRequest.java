package ex_oop.data;

public record LoginRequest(String username, String password) {
    public LoginRequest{
        System.out.println("Membuat Objek loginRequest");
    }
    public LoginRequest (String username){
        this(username," ");
    }
    public LoginRequest (){
        this(" "," ");
    }
}
