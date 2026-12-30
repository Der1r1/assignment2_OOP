public class Driver
{
    private final String name;
    private final String licenseNumber;

    Driver (String name, String licenseNumber)
    {
        if (name==null || licenseNumber==null || name.isBlank() || licenseNumber.isBlank())
        {
            throw new IllegalArgumentException("Name or license number is empty");
        }
        this.name=name;
        this.licenseNumber=licenseNumber;
    }
    public void displayDriverInfo()
    {
        System.out.println("Name: "+name+", license number: "+licenseNumber);
    }

    public String getName() { return name;}
}
