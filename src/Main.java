public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);
        Car spareCar = new Car("Kia", 2023, 5, "Diesel");

        Driver first = new Driver("Darya Avrakhova", "KZ100001");
        Driver second = new Driver("Ivan Ivanov", "KZ100002");

        car.assignDriver(first);
        motorcycle.assignDriver(first);
        truck.assignDriver(second);

        Vehicle[] vehicles = {car, motorcycle, truck, spareCar};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.println();
        }
    }
}