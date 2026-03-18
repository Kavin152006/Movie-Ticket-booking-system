package model;

public class Movie {

    private int id;
    private String movieName;
    private int seats;

    public Movie() {}

    public Movie(int id, String movieName, int seats) {
        this.id = id;
        this.movieName = movieName;
        this.seats = seats;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }

    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
}