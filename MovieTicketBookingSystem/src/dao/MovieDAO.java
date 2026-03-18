package dao;

import db.DBConnection;
import model.Movie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class MovieDAO {

    public List<Movie> getMovies() {

        List<Movie> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM movies";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                Movie m = new Movie(
                        rs.getInt("id"),
                        rs.getString("movie_name"),
                        rs.getInt("available_seats")
                );

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void bookTicket(int id, int seats) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "UPDATE movies SET available_seats = available_seats - ? WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, seats);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Ticket Booked Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}