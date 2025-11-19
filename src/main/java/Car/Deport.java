package Car;

import java.util.Objects;

public class Deport extends Car implements Exportable{
    private final double maxSpeed;

    public Deport(String band, String model, Fuel fuel, int year, double maxSpeed) {
        super(band, model, fuel, year);
        this.maxSpeed = maxSpeed;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    @Override
    public String getExportInfo() {
        return String.format(
                "Exportación del Vehículo Deportivo:\n" +
                        "Marca: %s\nModelo: %s\nAño: %d\nCombustible: %s\nVelocidad Máxima: %.1f km/h",
                super.getBrand(), super.getModel(), super.getYear(), super.getFuel(), maxSpeed
        );
    }

    @Override
    public String getDescription() {
        return "Tailored for those who love speed: the "+ super.getBrand() + ": " +super.getModel() + "reaches a top speed of " + maxSpeed +
                " km/h, delivering both elegance and performance in every corner.";
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Deport deport = (Deport) o;
        return Double.compare(maxSpeed, deport.maxSpeed) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), maxSpeed);
    }

    @Override
    public String toString() {
        return "Deport{" + super.toString()+
                "maxSpeed=" + maxSpeed +
                '}';
    }
}
