package tryresource;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadApp {
    public static void manualReader() {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("src/tryresource/README.md"));
            while (true) {
                String line = reader.readLine();
                if (line == null)
                    break;
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void tryeResourceReader() {
        // Try with resource akan otomatis menutup resource-nya
        try (BufferedReader reader = new BufferedReader(new FileReader("src/tryresource/README.md"))) {
            while (true) {
                String line = reader.readLine();
                if (line == null)
                    break;
                System.out.println(line);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        manualReader();
        System.out.println("==============");
        tryeResourceReader();
    }
}
