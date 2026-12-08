package lab2;

public class Car extends Vehicle implements Refuelable{

    private final double tankCapacity;  //объем бака, л
    private final double consumption;   //расход, л на 100 км
    private double fuel;                //топливо в баке, л

    public Car(String name, double speed, double tankCapacity, double consumption){
        super(name, speed);
        this.tankCapacity = tankCapacity;
        this.consumption = consumption;
        this.fuel = tankCapacity;
    }

    @Override
    public double getFuel() {
        return fuel;
    }

    @Override
    public double refuel(double liters) {

        if (liters <= 0) {
            throw new IllegalArgumentException("Количество топлива должно быть больше нуля");
        }

        double added = Math.min(liters, tankCapacity - fuel);
        fuel += added;

        return added;
    }

    @Override
    public String getType() {
        return "Car";
    }

    @Override
    public double getRange() {
        return fuel / consumption * 100;
    }

    @Override
    protected void spendEnergy(double distance) {
        fuel -= distance * consumption / 100;
    }
}
