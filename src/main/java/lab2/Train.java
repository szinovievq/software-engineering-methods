package lab2;

public class Train extends Vehicle{

    public Train(String name, double speed) {
        super(name, speed);
    }

    @Override
    public String getType() {
        return "Train";
    }

    @Override
    public double getRange() {
        return Double.POSITIVE_INFINITY;
    }

    @Override
    protected void spendEnergy(double distance) {
        //энергия не уменьшается
    }

}
