package secao05.exercicio06.entities;

public class Car {
    public String model;
    public double kmPerLiter;
    public double fuelInTank;

    public double range() {
        return kmPerLiter * fuelInTank;
    }

    public void refuel(double liters) {
        fuelInTank += liters;
    }

    public void drive(double distance){
        fuelInTank -= distance / kmPerLiter;

    }

    public String toString() {
        return model + ", " + String.format("%.2f", kmPerLiter)  + " km/l, " + String.format("%.2f", fuelInTank) + " L in tank, range: " + String.format("%.2f", range()) + " km";

    }

}
