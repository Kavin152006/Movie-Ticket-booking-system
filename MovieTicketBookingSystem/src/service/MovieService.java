package service;

import dao.MovieDAO;
import model.Movie;

import java.util.List;

public class MovieService {

    MovieDAO dao = new MovieDAO();

    public void showMovies() {

        List<Movie> list = dao.getMovies();

        for (Movie m : list) {

            System.out.println(
                    m.getId() + " " +
                    m.getMovieName() + " Seats: " +
                    m.getSeats()
            );
        }
    }

    public void bookTicket(int id, int seats) {

        dao.bookTicket(id, seats);
    }
}