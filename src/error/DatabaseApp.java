package error;

public class DatabaseApp {
    public static void connectDatabase(String username, String password) {
        if (username == null || password == null) {
            throw new DatabaseError("Failed to connect to database");
        }
    }

    public static void main(String[] args) {
        connectDatabase(null, null);
        System.out.println("Database connected");
    }
}
