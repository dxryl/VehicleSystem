/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author noahm
 */
public abstract class Vehicle {
    protected String brand;
    protected int speed;
    protected double fuelLevel;
    protected int year;
    
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.speed = 0;
        this.fuelLevel = 100;
    }
    
    public abstract void accelerate();

    public abstract void stop();

    public abstract void gas();
    
    public void displayInfo(){
        System.out.println("Brand:"+brand+" | Year:" +year+ "| Speed:"+speed+ "km/h"
                              +"| Fuel:"+fuelLevel + "%");
    }
}

