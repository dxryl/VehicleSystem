
public interface Automobile {
    int MAX_SPEED =240;
    int MAX_PASSENGERS = 5;
    String FUEL_TYPE = "Petrol";
    
    void turnOnEngine();

    void turnOffEngine();

    void honk();

    void refuel(double amount);
}
