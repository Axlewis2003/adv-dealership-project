package com.yearup.dealership;

public class LeaseContract extends Contract {

    public LeaseContract(String date, String customerName, String customerEmail,
                         Vehicle vehicleSold) {
        super(date, customerName, customerEmail, vehicleSold);
    }

    @Override
    public double getTotalPrice() {
        double price = getVehicleSold().getPrice();
        double expectedEndingValue = price * 0.50;  // car worth 50% at end
        double leaseFee = price * 0.07;             // 7% lease fee

        return expectedEndingValue + leaseFee;
    }

    @Override
    public double getMonthlyPayment() {
        double totalCost = getTotalPrice();
        double monthlyRate = 0.04 / 12; // 4% interest
        int months = 36;

        return (totalCost * monthlyRate) / (1 - Math.pow(1 + monthlyRate, -months));
    }
}
