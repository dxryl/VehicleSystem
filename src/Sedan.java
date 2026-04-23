/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author noahm
 */
public class Sedan extends Vehicle implements Automobile  {
    private int numberOfDoors;
    private boolean engineOn;
    
    public Sedan(String brand, int year, int numberOfDoors) {
        super(brand, year);
        this.numberOfDoors = numberOfDoors;
        this.engineOn = false; // engine off by default
    }
    @Override
    public void accelerate() {
        if(engineOn) {
            speed += 15;
            System.out.println(brand + " sedan accelerates smoothly. Speed: " + speed + " km/h");
        } else {
            System.out.println("Engine is off! Turn on the engine first.");
        }
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " sedan stops.");
    }

    @Override
    public void gas() {
        fuelLevel -= 15;
        System.out.println(brand + " sedan fuel level: " + fuelLevel + "%");
    }
    
     @Override
    public void turnOnEngine() {
        engineOn = true;
        System.out.println(brand + " sedan engine is now ON.");
    }

    @Override
    public void turnOffEngine() {
        engineOn = false;
        System.out.println(brand + " sedan engine is now OFF.");
    }

    @Override
    public void honk() {
        System.out.println(brand + " sedan: Beep beep!");
    }

    @Override
    public void refuel(double amount) {
        fuelLevel += amount;
        System.out.println(brand + " sedan refueled. Fuel level: " + fuelLevel + "%");
    }
    // Overloaded version 1 — accelerate by a specific amount
    public void accelerate(int amount) {
        if(engineOn) {
            speed += amount;
            System.out.println(brand + " sedan accelerates by " + amount + " km/h. Speed: " + speed + " km/h");
        } else {
            System.out.println("Engine is off! Turn on the engine first.");
        }
    }

    // Overloaded version 2 — accelerate with a gear specified
    public void accelerate(int amount, String gear) {
        if(engineOn) {
            speed += amount;
            System.out.println(brand + " sedan accelerates in " + gear + " gear by " + amount + " km/h. Speed: " + speed + " km/h");
        } else {
            System.out.println("Engine is off! Turn on the engine first.");
        }
    }
}
