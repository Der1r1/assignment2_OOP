public class Truck extends Vehicle
{
    private final double capacity;
    private final int numAxles;

    Truck(String brand, int year, double capacity, int numAxles)
    {
        super(brand, year);
        if (capacity<=0 || numAxles<1)
        {
            throw new IllegalArgumentException("Capacity or number of axles is invalid");
        }
        this.capacity=capacity;
        this.numAxles=numAxles;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: "+capacity+", number of axles: "+numAxles);
    }

    @Override
    public void startEngine() {
        System.out.println("Truck engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck engine stopped");
    }
}
