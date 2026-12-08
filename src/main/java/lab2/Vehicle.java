package lab2;

public abstract class Vehicle {

    private final String name;
    private final double speed;
    private double mileage;

    protected Vehicle(String name, double speed){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (speed <= 0) {
            throw new IllegalArgumentException("Скорость должна быть больше 0");
        }
        this.name = name;
        this.speed = speed;
    }

    public String getName(){
        return name;
    }

    public double getSpeed(){
        return speed;
    }

    public double getMileage(){
        return mileage;
    }

    public  abstract String getType();

    public abstract double getRange();

    protected  abstract void spendEnergy(double distance);

    public double getTravelTime(double distance){
        return distance / speed;
    }

    public boolean canTravel(double distance){
        return distance > 0 && distance <= getRange();
    }

    public double travel(double distance) {

        if (distance <= 0){
            throw new IllegalArgumentException("Расстояние должно быть больше нуля");
        }
        if (!canTravel(distance)) {
            throw new IllegalStateException(this + " не может проехать " + distance + " км.");
        }

        spendEnergy(distance);
        mileage += distance;

        return getTravelTime(distance);
    }

    @Override
    public String toString(){
        return getType() + " " + name;
    }

}
