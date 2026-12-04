package secao05.exercicio06.entities.application;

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
        return model + (", %.2f" + kmPerLiter + " km/l, ") + (fuelInTank + " L in tank, range: %.2f" + range() + " km");

    }

}
