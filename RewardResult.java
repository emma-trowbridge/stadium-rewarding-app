package com.itc475.stadiumrewardingapp.model;

public class RewardResult {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String preferredStand;
    private String seat;

    public RewardResult(String firstName, String lastName, String email, String phone, String preferredStand, String seat) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.preferredStand = preferredStand;
        this.seat = seat;
    }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getPreferredStand() { return preferredStand; }
    public String getSeat() { return seat; }
}
