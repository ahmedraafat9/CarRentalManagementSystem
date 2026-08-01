public class LuxuryCar extends Car{
    private double insuranceFee;
    private static final int minRentalDays = 3;

    public LuxuryCar(int id,String brand, String model,int year, double pricePerDay, double insuranceFee) {
        super(id, brand, model, year, pricePerDay);
        this.insuranceFee = insuranceFee;
    }

    public double getInsuranceFee() {
        return insuranceFee;
    }

    public int getMinRentalDays() {
        return minRentalDays;
    }


    @Override
    public double calculateCost(int days) {
        double base = (getPricePerDay() * days) + insuranceFee;
        return base * (1 + getTaxRate());
    }

    @Override
    public String displayDetails() {
        return super.displayDetails() + String.format(
                "| Insurance: $%.2f | Min Days: %d [LUXURY]",
                insuranceFee, minRentalDays
        );
    }
}
