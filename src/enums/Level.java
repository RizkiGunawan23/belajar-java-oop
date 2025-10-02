package enums;

public enum Level {
    STANDARD("Standard Level"),
    PREMIUM("Premium Level"),
    VIP("VIP Level");

    private String description;

    Level(String description) {
        System.out.println("Inisiasi enum");
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
