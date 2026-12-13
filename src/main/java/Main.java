import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Vehicle> rentedVehicles = new ArrayList<>();




            while (true) {
                try {

                System.out.println("\n===Veichle rental system===");
                System.out.println("1.Rent a car\t\t2.Rent a bike\n3.Rent a truck\t\t4.View rented vehicles\n5.EXIT");
                System.out.print("\nENTER YOUR CHOICE: ");
                int choose = sc.nextInt();
                sc.nextLine();


                if (choose <= 5 && choose >= 1) {
                    if (choose == 5) {
                        System.out.println("Thank you for using the Vehicle Rental System!");
                        break;
                    }
                    switch (choose) {
                        case 1:
                            String carModel;
                            int day;

                            System.out.println("Enter model's car: ");
                            carModel = sc.nextLine();
                            System.out.println("Enter a rental days: ");
                            day = sc.nextInt();

                            if (day <= 0) {
                                System.out.println("Rental days must be greater than zero.");
                                break;
                            }

                            Vehicle car = new Car(carModel, day);

                            car.displayDetails();
                            rentedVehicles.add(car);
                            break;
                        case 2:
                            String bikeBrand;
                            int hour;
                            System.out.println("Enter brand's bike: ");
                            bikeBrand = sc.nextLine();
                            System.out.println("Enter a rental hours: ");
                            hour = sc.nextInt();

                            if (hour <= 0) {
                                System.out.println("Rental hours must be greater than zero.");
                                break;
                            }

                            Vehicle bike = new Bike(bikeBrand, hour);

                            bike.displayDetails();
                            rentedVehicles.add(bike);
                            break;
                        case 3:
                            String truckType;
                            int week;
                            System.out.println("Enter type's truck: ");
                            truckType = sc.nextLine();
                            System.out.println("Enter a rental weeks: ");
                            week = sc.nextInt();

                            if (week <= 0) {
                                System.out.println("Rental weeks must be greater than zero.");
                                break;
                            }

                            Vehicle truck = new Truck(truckType, week);

                            truck.displayDetails();
                            rentedVehicles.add(truck);
                            break;
                        case 4:
                            if (rentedVehicles.isEmpty()) {
                                System.out.println("No vehicles have been rented yet.");
                                break;
                            }
                            for (Vehicle vehicle : rentedVehicles) {
                                vehicle.displayDetails();
                                System.out.println("---------------");
                            }
                            break;
                        default:
                            System.out.println("Invalid input");


                    }
                } else {
                    System.out.println("Invalid menu choice. Please choose 1-5");
                }
            }catch (InputMismatchException e ){
                    System.out.println("Invalid input. Please enter a valid number.");
                    sc.nextLine();
                }
        }
    }
}