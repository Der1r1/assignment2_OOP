public class Car extends Vehicle
{
    private final int doors;
    private final String fuelType;

    Car(String brand, int year, int doors, String fuelType)
    {
        super(brand, year);
        if (doors<1 || fuelType==null || fuelType.isBlank())
        {
            throw new IllegalArgumentException("Doors number is invalid or fuel type is empty");
        }
        this.doors=doors;
        this.fuelType=fuelType;

    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: "+doors+", fuel type: "+fuelType);
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stopped");
    }
}
