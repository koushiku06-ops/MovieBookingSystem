package com.movieapp.model;

public class Screen {
    private int id;
    private int theatreId;
    private String name;
    private int totalSeats;
    private String theatreName; // for joined display

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getTheatreId() { return theatreId; }
    public void setTheatreId(int theatreId) { this.theatreId = theatreId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    public String getTheatreName() { return theatreName; }
    public void setTheatreName(String theatreName) { this.theatreName = theatreName; }
}
