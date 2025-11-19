package Car;

import java.util.ArrayList;
import java.util.List;

public class Car_manager {
    private List<Car> cars;

    public Car_manager() {
        this.cars = new ArrayList<>();
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }
    public void addCar(Car car) {
        cars.add(car);
    }

    public void showCars() {
        cars.forEach(System.out::println);
    }
    public void findCarByYear(int year) {
        cars.stream().filter(car -> car.getYear()> year).forEach(System.out::println);
    }
    public void findCar(String model,Fuel fuel) {
        cars.stream().filter(car -> car.getModel().equalsIgnoreCase(model)&&car.getFuel().equals(fuel)).forEach(System.out::println);
    }
}
