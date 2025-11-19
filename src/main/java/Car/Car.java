package Car;

import java.util.Objects;

public abstract class Car {
    private final String brand;
    private final String model;
    private final Fuel fuel;
    private final int year;

    public Car(String brand, String model, Fuel fuel, int year) {
        this.brand = brand;
        this.model = model;
        this.fuel = fuel;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public Fuel getFuel() {
        return fuel;
    }

    public int getYear() {
        return year;
    }
    public abstract String getDescription();


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return year == car.year && Objects.equals(brand, car.brand) && Objects.equals(model, car.model) && fuel == car.fuel;
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, fuel, year);
    }

    @Override
    public String toString() {
        return
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", fuel=" + fuel +
                ", year=" + year
               ;
    }
}
