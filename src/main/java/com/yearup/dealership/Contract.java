package com.yearup.dealership;

public abstract class Contract {
    // These fields every contract needs
    private String date;
    private String customerName;
    private String customerEmail;
    private Vehicle vehicleSold;

    // Constructor - sets up the contract with basic info
    public Contract(String date, String customerName, String customerEmail, Vehicle vehicleSold) {
        this.date = date;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.vehicleSold = vehicleSold;
    }

    // Abstract methods - CHILD classes MUST implement these
    public abstract double getTotalPrice();
    public abstract double getMonthlyPayment();

    // Getters
    public String getDate() { return date; }
    public String getCustomerName() { return customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public Vehicle getVehicleSold() { return vehicleSold; }
}
