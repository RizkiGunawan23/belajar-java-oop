package enums;

class Customer {
    private Level level;

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }
}

public class EnumApp {
    public static void main(String[] args) {
        System.out.println("Sebelum panggil enum");
        System.out.println(Level.VIP);
        System.out.println("Setelah panggil enum");
        Customer customer = new Customer();
        System.out.println("Sebelum set level");
        customer.setLevel(Level.VIP);
        System.out.println("Setelah set level");
        System.out.println(customer.getLevel());
        System.out.println(customer.getLevel().getDescription());
        System.out.println(customer.getLevel().getClass().getName());
        System.out.println(customer.getLevel().getClass().getSimpleName());

        customer.setLevel(Level.PREMIUM);
        System.out.println(customer.getLevel());
        System.out.println(customer.getLevel().getDescription());
        System.out.println(customer.getLevel().getClass().getName());
        System.out.println(customer.getLevel().getClass().getSimpleName());

        String levelName = Level.VIP.name();
        System.out.println(levelName);
        System.out.println(levelName.getClass().getName());
        Level level = Level.valueOf("PREMIUM");
        System.out.println(level);
        System.out.println(level.getClass().getName());
        Level[] levels = Level.values();
        for (Level value : levels)
            System.out.println(value);
    }
}
