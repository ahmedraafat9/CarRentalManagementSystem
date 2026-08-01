public class Customer {
    private int id;
    private String name;
    private String phoneNumber;
    private int rentedCarId;
    private int numberOfRentedCars;
    private double totalPaid;

    private static int count = 0;

    public Customer(int id, String name, String phoneNumber){
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.rentedCarId = -1;
        this.numberOfRentedCars = 0;
        this.totalPaid = 0.0;
        count++;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public int getRentedCarId() {
        return rentedCarId;
    }
    public int getNumberOfRentedCars() {
        return numberOfRentedCars;
    }
    public double getTotalPaid() {
        return totalPaid;
    }


    public static int getCount() {
        return count;
    }

    public boolean hasCar(){
        return rentedCarId != -1;
    }

    public void rentCar (int carId, int days, double cost){
        this.rentedCarId = carId;
        this.numberOfRentedCars = days;
        this.totalPaid += cost;
    }


    public void returnCar (){
        this.rentedCarId = -1;
        this.numberOfRentedCars = 0;
    }

    public String displayInfo(){
        String carInfo = hasCar() ? ("Car ID " + rentedCarId) : "None";
        return String.format(
                "ID: %-4d | Name: %-15s | Phone: %-12s | Current Car: %-10s | Total Paid: $%.2f",
                id, name, phoneNumber, carInfo, totalPaid
        );
    }

}
