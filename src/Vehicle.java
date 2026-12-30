public abstract class Vehicle
{
    private final String brand;
    private final int year;
    private Driver driver;

    public abstract void startEngine();
    public abstract void stopEngine();

    protected Vehicle (String brand, int year)
    {
        if (brand==null || brand.isBlank() || year<1)
        {
            throw new IllegalArgumentException("Brand is empty or year is invalid");
        }
        this.brand=brand;
        this.year=year;
    }


    public void displayInfo()
    {
        System.out.println("Brand: "+brand+", year: "+year);
        if (driver==null)
        {
            System.out.println("Driver: not assigned");
        }
        else
        {
            System.out.println("Driver info:");
            driver.displayDriverInfo();
        }

    }

    protected String getBrand()
    {
        return brand;
    }

    void assignDriver(Driver driver)
    {
        this.driver=driver;
    }

}
