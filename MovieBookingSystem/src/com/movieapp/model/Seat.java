package com.movieapp.model;

public class Seat {
    private int id;
    private int screenId;
    private String seatNumber;
    private String seatType; // REGULAR, PREMIUM, VIP

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getScreenId() { return screenId; }
    public void setScreenId(int screenId) { this.screenId = screenId; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public String getSeatType() { return seatType; }
    public void setSeatType(String seatType) { this.seatType = seatType; }
}
