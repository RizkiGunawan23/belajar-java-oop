package staticexample;

public class Application {
    public static final int PROCESSOR;

    // static scope akan paling pertama dieksekusi sekali sebelum class ini
    // diintansiasi
    static {
        System.out.println("Static block Application dijalankan");
        PROCESSOR = Runtime.getRuntime().availableProcessors();
        System.out.println("Static block Application selesai");
    }
}