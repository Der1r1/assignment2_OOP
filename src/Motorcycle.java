public class Motorcycle extends Vehicle
{
    private final boolean hasSidecar;

    Motorcycle(String brand, int year, boolean hasSidecar)
    {
        super(brand, year);
        this.hasSidecar=hasSidecar;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Has side car: "+hasSidecar);
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle engine stopped");
    }
}
