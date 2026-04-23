/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author noahm
 */
public class Bus extends Vehicle{
   private int passengerCount;
   
   public Bus(String brand, int year) {
        super(brand, year);
        this.passengerCount = 0; 
    }
  @Override
    public void accelerate() {
        speed += 5; 
        System.out.println(brand + " bus accelerates. Speed: " + speed + " km/h");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " bus stops. Passengers may exit.");
    }

    @Override
    public void gas() {
        fuelLevel -= 30;
        System.out.println(brand + " bus fuel level: " + fuelLevel + "%");
    }
    
   public void boardPassenger() {
        passengerCount++;
        System.out.println("Passenger boarded. Total passengers: " + passengerCount);
    } 
}
