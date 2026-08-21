package com.movieapp.model;

public class ShowSeat {
    private int id;
    private int showId;
    private int seatId;
    private String status; // AVAILABLE, BOOKED

    // joined display fields
    private String seatNumber;
    private String seatType;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }
    public int getSeatId() { return seatId; }
    public void setSeatId(int seatId) { this.seatId = seatId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public String getSeatType() { return seatType; }
    public void setSeatType(String seatType) { this.seatType = seatType; }
}
