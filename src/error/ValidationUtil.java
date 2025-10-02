package error;

import records.LoginRequest;

public class ValidationUtil {
    public static void validate(LoginRequest loginRequest) throws ValidationException, NullPointerException {
        if (loginRequest.username() == null) {
            throw new NullPointerException("Username must not null");
        } else if (loginRequest.password() == null) {
            throw new NullPointerException("Password must not null");
        } else if (loginRequest.username().isBlank()) {
            throw new ValidationException("Username must not blank");
        } else if (loginRequest.password().isBlank()) {
            throw new ValidationException("Password must not blank");
        }
    }

    public static void validateRuntime(LoginRequest loginRequest) {
        if (loginRequest.username() == null) {
            throw new NullPointerException("Username must not null");
        } else if (loginRequest.password() == null) {
            throw new NullPointerException("Password must not null");
        } else if (loginRequest.username().isBlank()) {
            throw new BlankException("Username must not blank");
        } else if (loginRequest.password().isBlank()) {
            throw new BlankException("Password must not blank");
        }

    }
}
