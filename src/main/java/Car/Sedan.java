package Car;

import java.util.Objects;

public class Sedan extends Car{
    private int trunkCapacity;

    public Sedan(String mark, String model, Fuel fuel, int year, int trunkCapacity) {
        super(mark, model, fuel, year);
        this.trunkCapacity = trunkCapacity;
    }

    public int getTrunkCapacity() {
        return trunkCapacity;
    }

    @Override
    public String getDescription() {
        return "With its " + trunkCapacity + " liter spacious trunk and a comfort-focused design, the "+ super.getBrand() + ": " + super.getModel()
        + "is the ideal companion for family trips and daily commuting.";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Sedan sedan = (Sedan) o;
        return trunkCapacity == sedan.trunkCapacity;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), trunkCapacity);
    }

    @Override
    public String toString() {
        return "Sedan{" + super.toString()+
                "trunkCapacity=" + trunkCapacity +
                '}';
    }
}
