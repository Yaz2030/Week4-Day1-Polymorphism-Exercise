public class Car implements Vehicle{

    private String model;
     private final int dailyRate = 50;
     private int day;

    public Car() {
    }

    public Car(String model, int day) {
        this.model = model;
        this.day = day;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getDailyRate() {
        return dailyRate;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    @Override
    public double calculateRentalCost() {
        return this.dailyRate * this.day;
    }


    @Override
    public void displayDetails() {
        System.out.println("Car model: " + getModel());
        System.out.println("Number of days: " + getDay());
        System.out.println("Daily rental rate: " + getDailyRate());
        System.out.println("Rental cost: " + calculateRentalCost());

    }

}
