package lab2;

import java.util.List;

public class Dispatcher {

    private final List<Vehicle> vehicles;

    public Dispatcher(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public Vehicle chooseFastest(double distance) {
        Vehicle best = null;
        for (Vehicle v : vehicles) {
            if (v.canTravel(distance)
                    && (best == null || v.getTravelTime(distance) < best.getTravelTime(distance))) {
                best = v;
            }
        }
        return best;
    }

    public double send(double distance) {
        Vehicle v = chooseFastest(distance);
        if (v == null) {
            throw new IllegalStateException("Нет транспорта на " + distance + " км");
        }
        return v.travel(distance);
    }

}
