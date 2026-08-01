import java.sql.SQLOutput;
import java.util.Scanner;


public class Main {

    private static final int maxCars = 20;
    private static final int maxCustomers = 20;

    private static Car[] cars = new Car[maxCars];
    private static int carArrCount = 0;

    private static Customer[] customers = new Customer[maxCustomers];
    private static int customerArrCount = 0;


    private static double totalIncome = 0 ;

    private static Scanner scanner = new Scanner(System.in);





    public static void main(String[] args) {
        printWelcomeMessage();

        int choice ;

        do {
            printMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: addRegularCar(); break;
                case 2: addLuxuryCar(); break;
                case 3: addCustomer(); break;
                case 4: displayAllCars(); break;
                case 5: displayAvailableCars(); break;
                case 6: rentCar(); break;
                case 7: returnCar(); break;
                case 8: searchCarById(); break;
                case 9: searchCarByBrand(); break;
                case 10: displayAllCustomers(); break;
                case 0 : printGoodbyeMessage(); break;
                default:
                    System.out.println("Invalid choice. Please try again.");

            }
        }while (choice != 0);


    }


    //=================================================================================================

    private static void printWelcomeMessage() {
        System.out.println("========================================");
        System.out.println(" WELCOME TO SPEEDWAY RENTALS SYSTEM");
        System.out.println("========================================");
    }

    private static void printMenu() {
        System.out.println("\n========================================");
        System.out.println(" SPEEDWAY RENTALS SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Regular Car");
        System.out.println("2. Add Luxury Car");
        System.out.println("3. Add Customer");
        System.out.println("4. Display All Cars");
        System.out.println("5. Display Available Cars");
        System.out.println("6. Rent a Car");
        System.out.println("7. Return a Car");
        System.out.println("8. Search Car by ID");
        System.out.println("9. Search Car by Brand");
        System.out.println("10. Display All Customers");
        System.out.println("0. Exit");
        System.out.println("========================================");
    }

    private static void printGoodbyeMessage() {
        System.out.println("\n========================================");
        System.out.println(" Thank you for using SpeedWay Rentals!");
        System.out.println(" Total Cars Registered   : " + Car.getCarCount());
        System.out.println(" Total Customers Registered: " + Customer.getCount());
        System.out.printf(" Total Income Collected  : $%.2f%n", totalIncome);
        System.out.println("========================================");
    }


    //============================================================================================

    private static void addRegularCar() {
        System.out.println("\n --- Add Regular Car ---");
        if (carArrCount >= maxCars) {
            System.out.println("Cannot add car : fleet is full (max " + maxCars + ").");
            return;
        }

        int id = readInt("Car ID: ");
        if (findCarById(id) != null) {
            System.out.println("Cannot add car : car with ID " + id + " already exists.");
            return;
        }

        String brand = readString("Brand: ");
        String model = readString("Model: ");

        int year = readInt("Year: ");
        if (year < 1990 || year > 2026) {
            System.out.println("Invalid year. Must be between 1990 and 2026.");
            return;
        }

        double price = readDouble("Price per day: ");
        if (price <= 0 ){
            System.out.println("Invalid price. Must be greater than 0.");
            return;
        }

        Car car = new Car(id, brand, model, year, price);
        cars[carArrCount++] = car;
        System.out.println("Regular car added successfully with ID " + id );
    }
    private static void addLuxuryCar() {
        System.out.println("\n --- Add Luxury Car ---");
        if ( carArrCount >= maxCars) {
            System.out.println("Cannot add car : fleet is full (max " + maxCars + ").");
            return;
        }
        int id = readInt("Car ID: ");
        if (findCarById(id) != null) {
            System.out.println("Cannot add car : car with ID " + id + " already exists.");
            return;
        }

        String brand = readString("Brand: ");
        String model = readString("Model: ");
        int year = readInt("Year: ");
        if (year < 1990 || year > 2026) {
            System.out.println("Invalid year. Must be between 1990 and 2026.");
            return;
        }

        double price = readDouble("Price per day: ");
        if (price <= 0 ){
            System.out.println("Invalid price. Must be greater than 0.");
            return;
        }

        double insuranceFee = readDouble("Insurance Fee: ");
        if (insuranceFee < 0 ){
            System.out.println("Invalid insurance fee. cannot be negative.");
            return;
        }

        LuxuryCar luxuryCar = new LuxuryCar(id, brand, model, year, price, insuranceFee);
        cars[carArrCount++] = luxuryCar;
        System.out.println("Luxury car added successfully with ID " + id );
    }

    private static void addCustomer() {
        System.out.println("\n --- Add Customer ---");
        if (customerArrCount >= maxCustomers) {
            System.out.println("Cannot add customer : Customer list is full (max " + maxCustomers + ").");
            return;
        }
        int id = readInt("Customer ID: ");
        if (findCustomerById(id) != null) {
            System.out.println("Cannot add customer : customer with ID " + id + " already exists.");
            return;
        }

        String name = readString("Name: ");
        String phone = readString("Phone: ");

        Customer customer = new Customer(id, name, phone);
        customers[customerArrCount++] = customer;
        System.out.println("Customer "+ name + " added successfully with ID " + id);
    }

    private static void displayAllCars() {
        System.out.println("\n --- Display All Cars in Fleet---");
        if (carArrCount == 0){
            System.out.println("No cars in Fleet");
            return;
        }
        for (int i = 0; i < carArrCount; i++){
            System.out.println((i+1) + "." + cars[i].displayDetails());
        }
    }

    private static void displayAvailableCars() {
        System.out.println("\n --- Display Available Cars in Fleet---");
        int fount = 0;
        for (int i = 0; i < carArrCount; i++){
            if (cars[i].isAvailable()){
                fount++;
                System.out.println(fount + "." + cars[i].displayDetails());
            }
        }
        if (fount == 0){
            System.out.println("No cars are currently available in Fleet");
        }else {
            System.out.println("Available cars in Fleet: " + fount);
        }
    }

    private static void rentCar(){
        System.out.println("\n --- Rent Car ---");

        int customerId = readInt("Customer ID: ");
        Customer customer = findCustomerById(customerId);
        if (customer == null){
            System.out.println("Cannot find customer with ID " + customerId);
            return;
        }

        if (customer.hasCar()){
            System.out.println("this customer already has a car with ID " + customerId+". Return it first.");
            return;
        }

        int carId = readInt("Car ID: ");
        Car car = findCarById(carId);
        if (car == null){
            System.out.println("Car not found with ID " + carId);
            return;
        }
        if (!car.isAvailable()){
            System.out.println("this car is already rented");
            return;
        }

        int days = readInt("Number of days: ");
        if (days <= 0){
            System.out.println("Invalid number of days. Must be greater than 0.");
            return;
        }

        if (car instanceof LuxuryCar){
            LuxuryCar luxuryCar = (LuxuryCar) car;
            if (days < luxuryCar.getMinRentalDays()){
                System.out.println("Luxury car requires a minimum of " + luxuryCar.getMinRentalDays() + " days.");
                return;
            }
        }

        double cost = car.calculateCost(days);

        car.setAvailable(false);
        customer.rentCar(car.getId(), days, cost);
        totalIncome += cost;

        System.out.println("\n--- Rental Receipt ---");
        System.out.println("Customer : " + customer.getName());
        System.out.println("Car      : " + car.getBrand() + " " + car.getModel());
        System.out.println("Days     : " + days);
        System.out.printf ("Total Cost (including tax): $%.2f%n", cost);



    }


    private static void returnCar (){
        System.out.println("\n --- Return Car ---");

        int customerId = readInt("Customer ID: ");
        Customer customer = findCustomerById(customerId);
        if (customer == null){
            System.out.println("Cannot find customer with ID " + customerId);
            return;
        }
        if (!customer.hasCar()){
            System.out.println("this customer does not have a car to return with ID " + customerId);
            return;
        }

        Car car = findCarById(customer.getRentedCarId());
        if (car != null){
            car.setAvailable(true);
        }
        customer.returnCar();

        System.out.println("car has been returned successfully");

    }


    private static void searchCarById(){
        System.out.println("\n --- Search Car By ID ---");

        int id = readInt("Car ID: ");
        Car car = findCarById(id);
        if (car == null){
            System.out.println("Cannot find car with ID " + id);
        }else  {
            System.out.println(car.displayDetails());
        }
    }

    private static void searchCarByBrand(){
        System.out.println("\n --- Search Car By Brand ---");
        String brand = readString("Brand: ");

        int found = 0;
        for ( int i = 0; i < carArrCount; i++){
            if (cars[i].getBrand().equalsIgnoreCase(brand)){
                found++;
                System.out.println(found + ". " + cars[i].displayDetails());
            }
        }
        if (found == 0){
            System.out.println("No cars found with that brand");
        }else  {
            System.out.println("Found cars with that brand: " + found);
        }

    }

    private static void displayAllCustomers() {
        System.out.println("\n --- Display All Customers ---");
        if (customerArrCount == 0){
            System.out.println("No customers found");
            return;
        }
        for ( int i = 0; i < customerArrCount; i++){
            System.out.println((i+1)+ ". " + customers[i].displayInfo());
        }
    }






    //======================================================================================
    private static Car findCarById(int id) {
        for (int i = 0; i < carArrCount; i++) {
            if (cars[i].getId() == id) return cars[i];
        }
        return null;
    }

    private static Customer findCustomerById(int id) {
        for (int i = 0; i < customerArrCount; i++) {
            if (customers[i].getId() == id) return customers[i];
        }
        return null;
    }


    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("[!] Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("[!] Please enter a valid number.");
            }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}




