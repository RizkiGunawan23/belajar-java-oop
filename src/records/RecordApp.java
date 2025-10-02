package records;

public class RecordApp {
    public static void main(String[] args) {
        LoginRequest loginRequest = new LoginRequest("username1", "password1");
        System.out.println(loginRequest);
        System.out.println(loginRequest.username());
        System.out.println(loginRequest.password());
        loginRequest.sayHello();

        loginRequest = new LoginRequest("username2");
        System.out.println(loginRequest);
        System.out.println(loginRequest.username());
        System.out.println(loginRequest.password());
        loginRequest.sayHello();

        loginRequest = new LoginRequest();
        System.out.println(loginRequest);
        System.out.println(loginRequest.username());
        System.out.println(loginRequest.password());
        loginRequest.sayHello();
    }
}
