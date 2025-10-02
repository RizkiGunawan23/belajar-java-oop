package records;

public record LoginRequest(String username, String password) {
    // Compact constructor akan dipanggil setiap kali instance dibuat
    public LoginRequest {
        System.out.println("LoginRequest instance created");
    }

    // Overloaded constructors untuk memberikan nilai default
    public LoginRequest(String username) {
        this(username, "defaultpassword");
    }

    // Constructor tanpa parameter dengan nilai default
    public LoginRequest() {
        this("defaultusername", "defaultpassword");
    }

    public void sayHello() {
        System.out.println("Hello my name is " + username);
        // this.password = "changedpassword"; // Error: Records are immutable
    }
}