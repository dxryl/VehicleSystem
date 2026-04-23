/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author noahm
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Sedan myCar = new Sedan("Toyota", 2022, 4);

        System.out.println("=== Vehicle Info ===");
        myCar.displayInfo(); // inherited from Vehicle

        System.out.println("\n=== Starting the Car ===");
        myCar.turnOnEngine(); // from Automobile interface

System.out.println("\n=== Demonstrating OVERRIDING ===");
// Vehicle reference pointing to a Sedan object
// Java will run Sedan's version of accelerate() not Vehicle's
Vehicle v = new Sedan("Honda", 2020, 4);
((Sedan) v).turnOnEngine(); // cast to Sedan so we can call turnOnEngine
v.accelerate();
        
        System.out.println("\n=== Demonstrating OVERLOADING ===");
        
     myCar.turnOnEngine();
        
        myCar.accelerate();              // version 1 — no parameters
        myCar.accelerate(30);            // version 2 — with amount
        myCar.accelerate(20, "third");   // version 3 — with amount and gear

        System.out.println("\n=== Stopping the Car ===");
        myCar.stop();

        System.out.println("\n=== Final Vehicle Info ===");
        myCar.displayInfo(); 
    }
    
}
