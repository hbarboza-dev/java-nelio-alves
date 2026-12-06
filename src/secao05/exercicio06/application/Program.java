package secao05.exercicio06.application;

import secao05.exercicio06.entities.Car;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Car car = new Car();

        System.out.println("Enter car data:");
        System.out.print("Model: ");
        car.model = sc.nextLine();
        System.out.print("Km per liter: ");
        car.kmPerLiter = sc.nextDouble();
        System.out.print("Fuel in tank: ");
        car.fuelInTank = sc.nextDouble();

        System.out.println();
        System.out.println("Car data: " + car);

        System.out.println();
        System.out.print("Enter the liters to refuel: ");
        double liters = sc.nextDouble();
        car.refuel(liters);

        System.out.println();
        System.out.println("Updated data: " + car);

        System.out.println();
        System.out.print("Enter the distance to drive (km): ");
        double distance = sc.nextDouble();
        car.drive(distance);

        System.out.println();
        System.out.println("Updated data: " + car);

        sc.close();
    }
}
