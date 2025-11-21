package com.itc475.stadiumrewardingapp.model;

import java.util.List;

public class PreferenceSummary {
    private String name;
    private int availableSeats;
    private int preferredSeats;
    private double discountPrice;
    private double estimatedEarnings;
    private List<String> reservedSeats;

    public PreferenceSummary() {}

    public PreferenceSummary(String name, int availableSeats, int preferredSeats,
                             double discountPrice, List<String> reservedSeats) {
        this.name = name;
        this.availableSeats = availableSeats;
        this.preferredSeats = preferredSeats;
        this.discountPrice = discountPrice;
        this.reservedSeats = reservedSeats;
        computeEstimatedEarnings();
    }

    public void computeEstimatedEarnings() {
        int seatsUsed = Math.min(preferredSeats, availableSeats);
        this.estimatedEarnings = seatsUsed * discountPrice;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public int getPreferredSeats() { return preferredSeats; }
    public void setPreferredSeats(int preferredSeats) {
        this.preferredSeats = preferredSeats;
        computeEstimatedEarnings();
    }

    public double getDiscountPrice() { return discountPrice; }
    public void setDiscountPrice(double discountPrice) { this.discountPrice = discountPrice; }

    public double getEstimatedEarnings() { return estimatedEarnings; }

    public List<String> getReservedSeats() { return reservedSeats; }
    public void setReservedSeats(List<String> reservedSeats) { this.reservedSeats = reservedSeats; }
}
