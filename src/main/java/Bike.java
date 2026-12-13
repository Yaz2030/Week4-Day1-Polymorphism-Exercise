public class Bike implements Vehicle{
    private String brand;
    private final int hourlyRate = 10;
    private int hour;

    public Bike(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getHourlyRate() {
        return hourlyRate;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    @Override
    public double calculateRentalCost() {
        return getHour() * getHourlyRate();
    }


    @Override
    public void displayDetails() {
        System.out.println("Bike brand: " + getBrand());
        System.out.println("Number of hours: " + getHour());
        System.out.println("Hourly rental rate: " + getHourlyRate());
        System.out.println("Rental cost: " + calculateRentalCost());
    }

}
