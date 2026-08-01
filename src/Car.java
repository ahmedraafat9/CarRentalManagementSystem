public class Car {
    private int id;
    private String brand;
    private String model;
    private int year;
    private double pricePerDay;
    private boolean available;


    private static int carCount = 0;
    private static final double taxRate = 0.14;


    //=======================================================================================
    public Car (int id, String brand, String model, int year, double pricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.pricePerDay = pricePerDay;
        this.available = true;
        carCount++;
    }

    public Car (int id, String brand, String model, int year, double pricePerDay, boolean available) {
        this(id, brand, model, year, pricePerDay);
        this.available = available;
    }
    //========================================================================================

    public int getId() {
        return id;
    }
    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public int getYear() {
        return year;
    }
    public double getPricePerDay() {
        return pricePerDay;
    }
    public boolean isAvailable() {
        return available;
    }
    //========================================================================================

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public static int getCarCount() {
        return carCount;
    }
    public static double getTaxRate() {
        return taxRate;
    }
    public double calculateCost(int days) {
        return pricePerDay * days * (1 + taxRate);
    }


    public String displayDetails() {
        return String.format(
                "ID: %-4d | Brand: %-10s | Model: %-10s | Year: %-4d | Price/Day: $%-8.2f | %s",
                id, brand, model, year, pricePerDay, (available ? "Available" : "Rented")
        );
    }

}
