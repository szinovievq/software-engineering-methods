package lab2;

public class Airplane extends Vehicle implements Refuelable, Flyable {

    private static final double TAKEOFF_LANDING_TIME = 1.0;

    private final double tankCapacity;
    private final double consumption;
    private double fuel;
    private boolean inAir;

    public Airplane(String name, double speed, double tankCapacity, double consumption) {
        super(name, speed);
        this.tankCapacity = tankCapacity;
        this.consumption = consumption;
        this.fuel = tankCapacity;
    }

    @Override
    public boolean isInAir() {
        return inAir;
    }

    @Override
    public void takeOff() {
        if (inAir){
            throw new IllegalStateException("Самолет уже в воздухе");
        }
        inAir = true;
    }

    @Override
    public void land() {
        if (!inAir){
            throw new IllegalStateException("Самолет уже на земле");
        }
        inAir = false;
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
        return "Airplane";
    }

    @Override
    public double getRange() {
        return fuel / consumption * 100;
    }

    @Override
    protected void spendEnergy(double distance) {
        fuel -= distance * consumption / 100;
    }

    @Override
    public double getTravelTime(double distance) {
        return super.getTravelTime(distance) + TAKEOFF_LANDING_TIME;
    }

    @Override
    public double travel(double distance){
        double time = super.travel(distance);
        takeOff();
        land();
        return time;
    }
}
