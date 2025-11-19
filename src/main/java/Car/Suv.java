package Car;

import java.util.Objects;

public class Suv extends Car{
    private final Drivetype drivetype;

    public Suv(String band, String model, Fuel fuel, int year, Drivetype drivetype) {
        super(band, model, fuel, year);
        this.drivetype = drivetype;
    }

    public Drivetype getDrivetype() {
        return drivetype;
    }

    @Override
    public String getDescription() {
        return "The "+ super.getBrand()+ ": " + super.getModel()+ " is equipped with 4x2/4x4 drivetrain options, " +
                "making it an SUV that has no fear of leaving paved roads. It is perfect for outdoor adventures, challenging terrain, and weekend getaways full of power and safety.";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Suv suv = (Suv) o;
        return drivetype == suv.drivetype;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), drivetype);
    }

    @Override
    public String toString() {
        return "Suv{" + super.toString()+
                "drivetype=" + drivetype +
                '}';
    }
}
