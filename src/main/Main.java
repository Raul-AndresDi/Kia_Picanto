
package main;

import decorators.*;
import model.Car;
import model.PicantoBase;
import java.text.NumberFormat;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        NumberFormat fmt = NumberFormat.getNumberInstance(new Locale("es", "CO"));

        System.out.println("==============================");
        System.out.println("   KIA PICANTO CONFIGURATOR");
        System.out.println("==============================\n");

        // --- Car 1: Vibrant MT with rims and sound system ---
        Car car1 = new PicantoBase("Vibrant MT", 48_900_000);
        car1 = new Rims(car1);
        car1 = new SoundSystem(car1);

        System.out.println("Car 1:");
        System.out.println("  " + car1.getDescription());
        System.out.println("  Price: " + fmt.format(car1.getCost()));

        // --- Car 2: Zenith AT with upholstery, camera and sensors ---
        Car car2 = new PicantoBase("Zenith AT", 62_900_000);
        car2 = new LeatherUpholstery(car2);
        car2 = new RearCamera(car2);
        car2 = new ParkingSensors(car2);

        System.out.println("\nCar 2:");
        System.out.println("  " + car2.getDescription());
        System.out.println("  Price: " + fmt.format(car2.getCost()));

        // --- Car 3: Zenith MT with rims and parking sensors ---
        Car car3 = new PicantoBase("Zenith MT", 55_900_000);
        car3 = new Rims(car3);
        car3 = new ParkingSensors(car3);

        System.out.println("\nCar 3:");
        System.out.println("  " + car3.getDescription());
        System.out.println("  Price: " + fmt.format(car3.getCost()));

        // --- Car 4: GT Line AT fully loaded ---
        Car car4 = new PicantoBase("GT Line AT", 71_900_000);
        car4 = new Rims(car4);
        car4 = new LeatherUpholstery(car4);
        car4 = new Sunroof(car4);
        car4 = new SoundSystem(car4);
        car4 = new RearCamera(car4);
        car4 = new ParkingSensors(car4);

        System.out.println("\nCar 4 (fully loaded):");
        System.out.println("  " + car4.getDescription());
        System.out.println("  Price: " + fmt.format(car4.getCost()));

        System.out.println("\n==============================");
    }
}