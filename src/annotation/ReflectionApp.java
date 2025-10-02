package annotation;

public class ReflectionApp {
    public static void main(String[] args) {
        CreateUserRequest request = new CreateUserRequest("username", "password");
        ValidationUtil.validationReflection(request);
    }
}
