public class Truck implements Vehicle{
    private String type;
    private int week;
    private final int weeklyRental = 500;

    public Truck(String type, int week) {
        this.type = type;
        this.week = week;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getWeek() {
        return week;
    }

    public void setWeek(int week) {
        this.week = week;
    }

    public int getWeeklyRental() {
        return weeklyRental;
    }

    @Override
    public double calculateRentalCost() {
        return getWeek() * getWeeklyRental();
    }


    @Override
    public void displayDetails() {
        System.out.println("Truck type: " + getType());
        System.out.println("Number of weeks: " + getWeek());
        System.out.println("weekly rental rate: " + getWeeklyRental());
        System.out.println("Rental cost: " + calculateRentalCost());
    }
}
