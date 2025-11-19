package Car;

import java.util.Arrays;

public class CarClient {
    public static void main(String[] args) {
        Car car = new Deport("BMW","U5",Fuel.GASOLINE,2021,650.0);
        Car car1= new Sedan("TOYOTA","CROWN",Fuel.DIESEL,2023,65);
        Car car2 = new Suv("KIA","SPORT",Fuel.ELECTRIC,2022,Drivetype.DRIVE_4X4);
        Car_manager car_manager = new Car_manager();
        car_manager.addCar(car);
        car_manager.addCar(car1);
        car_manager.addCar(car2);

        car_manager.showCars();
        System.out.println("************************");
        car_manager.findCarByYear(2022);
        System.out.println("************************");
        car_manager.findCar("Sport",Fuel.ELECTRIC);
        System.out.println("************************");


        ExportReportPrinter exportReportPrinter = new ExportReportPrinter();
        exportReportPrinter.printReport((Exportable) car);
    }
}
