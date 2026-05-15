package com.yearup.dealership;

public class SalesContract extends Contract {
    private boolean isFinanced;

    public SalesContract(String date, String customerName, String customerEmail,
                         Vehicle vehicleSold, boolean isFinanced) {
        super(date, customerName, customerEmail, vehicleSold); // calls Contract constructor
        this.isFinanced = isFinanced;
    }

    @Override
    public double getTotalPrice() {
        double price = getVehicleSold().getPrice();
        double salesTax = price * 0.05;          // 5% tax
        double recordingFee = 100;
        double processingFee = price < 10000 ? 295 : 495;

        return price + salesTax + recordingFee + processingFee;
    }

    @Override
    public double getMonthlyPayment() {
        if (!isFinanced) return 0; // no monthly payment if not financed

        double totalPrice = getTotalPrice();
        double rate = getVehicleSold().getPrice() >= 10000 ? 0.0425 : 0.0525;
        int months = 48;

        // Standard loan formula
        double monthlyRate = rate / 12;
        return (totalPrice * monthlyRate) / (1 - Math.pow(1 + monthlyRate, -months));
    }

    public boolean isFinanced() { return isFinanced; }
}