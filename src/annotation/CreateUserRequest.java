package annotation;

public class CreateUserRequest {
    @NotBlank
    private String username;

    @NotBlank
    private String password;

    public CreateUserRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
