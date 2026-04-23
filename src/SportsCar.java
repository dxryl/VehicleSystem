/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author noahm
 */
public class SportsCar extends Vehicle implements Automobile {
   private boolean turboOn;
    private boolean engineOn;
    
    public SportsCar(String brand, int year) {
        super(brand, year);
        this.turboOn = false;
        this.engineOn = false;
    }
    @Override
    public void accelerate() {
        if(engineOn) {
            speed += turboOn ? 50 : 30; // turbo gives extra speed boost if its true use 50 otherwise use 30
            System.out.println(brand + " sports car launches! Speed: " + speed + " km/h");
        } else {
            System.out.println("Engine is off! Turn on the engine first.");
        }
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " sports car brakes hard and stops.");
    }

    @Override
    public void gas() {
        fuelLevel -= 25; // sports cars burn more fuel
        System.out.println(brand + " sports car fuel level: " + fuelLevel + "%");
    }
    @Override
    public void turnOnEngine() {
        engineOn = true;
        System.out.println(brand + " sports car engine ROARS on.");
    }

    @Override
    public void turnOffEngine() {
        engineOn = false;
        System.out.println(brand + " sports car engine turns off.");
    }

    @Override
    public void honk() {
        System.out.println(brand + " sports car: BEEEEP!");
    }

    @Override
    public void refuel(double amount) {
        fuelLevel += amount;
        System.out.println(brand + " sports car refueled. Fuel level: " + fuelLevel + "%");
    }
    public void activateTurbo() {
        turboOn = true;
        System.out.println(brand + " turbo activated!");
    }
    
}
