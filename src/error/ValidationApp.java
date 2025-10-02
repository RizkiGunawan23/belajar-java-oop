package error;

import records.LoginRequest;

public class ValidationApp {
    public static void main(String[] args) {
        LoginRequest loginRequest = new LoginRequest("", "sdfa");
        try {
            ValidationUtil.validate(loginRequest);
            // } catch (ValidationException e) {
            // System.out.println("Error validation: " + e.getMessage());
            // } catch (NullPointerException e) {
            // System.out.println("Error null pointer: " + e.getMessage());
        } catch (ValidationException | NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Validation process finished");
        }

        ValidationUtil.validateRuntime(loginRequest);
        System.out.println("Program finished");
    }
}
