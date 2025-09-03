package carinsurancecalculation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class CarInsuranceCalculation {

    // Vehicle class will hold basic car details
    static class Vehicle {
        private String make;
        private String model;
        private int year;

        public Vehicle(String make, String model, int year) {
            this.make = make;
            this.model = model;
            this.year = year;
        }

        // Getters
        public String getMake() {
            return make;
        }

        public String getModel() {
            return model;
        }

        public int getYear() {
            return year;
        }
    }

    // Car extends Vehicle and adds insurance details
    static class Car extends Vehicle {
        private int id;   // Car ID entered by the user
        private int age;
        private int baseRate;
        private static final int[] ageSurcharge = {500, 300, 200, 100};

        public Car(int id, String make, String model, int year, int baseRate, int currentYear) {
            super(make, model, year);
            this.id = id;
            this.baseRate = baseRate;
            this.age = currentYear - year;
        }

        public int getId() {
            return id;
        }

        // Calculate insurance
        public int calculateInsurance() {
            int surcharge;
            if (age > 10) {
                surcharge = ageSurcharge[0];
            } else if (age > 7) {
                surcharge = ageSurcharge[1];
            } else if (age > 4) {
                surcharge = ageSurcharge[2];
            } else {
                surcharge = ageSurcharge[3];
            }
            return baseRate + surcharge;
        }

        // Calculate 20% of the final insurance
        public double calculateTwentyPercent() {
            return calculateInsurance() * 0.20;
        }

        // Print single car report
        public void printReport() {
            System.out.println("----- Insurance Report -----");
            System.out.println("Car ID: " + id);
            System.out.println("Car Make: " + getMake());
            System.out.println("Car Model: " + getModel());
            System.out.println("Year of Manufacture: " + getYear());
            System.out.println("Age of Car: " + age + " years");
            System.out.println("Base Insurance Rate: R" + baseRate);
            System.out.println("Total Insurance to Pay: R" + calculateInsurance());
            System.out.println("20% of Final Insurance: R" + calculateTwentyPercent());
            System.out.println("----------------------------");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Car> carList = new ArrayList<>();

        boolean keepRunning = true;

        while (keepRunning) {
            System.out.println("\n==== Car Insurance Menu ====");
            System.out.println("1. Add a Car");
            System.out.println("2. View All Cars");
            System.out.println("3. Delete a Car");
            System.out.println("4. Quit");
            System.out.print("Choose an option (1-4): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1: // Add a car
                    System.out.print("Enter Car ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter car make: ");
                    String make = scanner.nextLine();

                    System.out.print("Enter car model: ");
                    String model = scanner.nextLine();

                    System.out.print("Enter year of manufacture: ");
                    int year = scanner.nextInt();

                    System.out.print("Enter base insurance rate: ");
                    int baseRate = scanner.nextInt();

                    System.out.print("Enter current year: ");
                    int currentYear = scanner.nextInt();
                    scanner.nextLine();

                    Car car = new Car(id, make, model, year, baseRate, currentYear);
                    carList.add(car);

                    System.out.println("\nCar added successfully!");
                    car.printReport();
                    break;

                case 2: // View all cars
                    if (carList.isEmpty()) {
                        System.out.println("\nNo cars have been added yet.");
                    } else {
                        System.out.println("\n==== List of Cars ====");
                        for (Car c : carList) {
                            System.out.println("Car ID: " + c.getId() +
                                               " | " + c.getMake() + " " + c.getModel() +
                                               " | Final Insurance: R" + c.calculateInsurance());
                        }
                    }
                    break;

                case 3: // Delete a car
                    System.out.print("\nEnter Car ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();

                    Iterator<Car> iterator = carList.iterator();
                    boolean found = false;
                    while (iterator.hasNext()) {
                        Car c = iterator.next();
                        if (c.getId() == deleteId) {
                            iterator.remove();
                            found = true;
                            System.out.println("Car with ID " + deleteId + " deleted successfully.");
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Car with ID " + deleteId + " not found.");
                    }
                    break;

                case 4: // Quit
                    keepRunning = false;
                    System.out.println("Thanks for using the Insurance Calculator!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}