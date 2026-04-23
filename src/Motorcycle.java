/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author noahm
 */
public class Motorcycle extends Vehicle {
   public Motorcycle(String brand, int year) {
        super(brand, year); 
    } 
   @Override
  public void accelerate() {
        speed += 20; 
        System.out.println(brand + " motorcycle accelerates! Speed: " + speed + " km/h");
    }
  @Override
 public void stop() {
        speed = 0;
        System.out.println(brand + " motorcycle stops.");
    }
   @Override
   public void gas() {
        fuelLevel -= 10; 
        System.out.println(brand + " fuel level: " + fuelLevel + "%");
    }
  
  
   
}
