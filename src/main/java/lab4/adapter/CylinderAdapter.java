package lab4.adapter;

public class CylinderAdapter extends GasCylinder implements CylinderOperations {
    public CylinderAdapter(double volume, double mass, double molar) {
        super(volume, mass, molar);
    }

    @Override
    public void modifVolume(double dV) {
        double newVolume = volume + dV;
        if (!Double.isFinite(newVolume) || newVolume <= 0) {
            throw new IllegalArgumentException("Объем баллона должен быть конечным и положительным");
        }
        volume = newVolume;
    }

    @Override
    public double getDp(int t0, int t1) {
        return super.getPressure(t1) - super.getPressure(t0);
    }

    @Override
    public String passport() {
        return super.toString();
    }
}
