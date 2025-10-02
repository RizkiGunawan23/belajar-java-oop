package carinterface;

public interface ICar extends IBrand, IMaintenance {
    void drive();

    default boolean isBig() {
        return false;
    }
}