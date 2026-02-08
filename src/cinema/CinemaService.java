package cinema;

import cinema.model.Seat;
import cinema.model.CinemaInfo;
import cinema.response.PurchaseResponse;
import cinema.response.StatsResponse;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CinemaService {
    private static final int rows = 9;
    private static final int cols = 9;
    private CinemaInfo cinemaInfo;

    private final Map<String, Seat> soldSeats = new HashMap<>();

    public CinemaInfo getCinemaInfo() {
        if (cinemaInfo == null) {
            cinemaInfo = new CinemaInfo(rows, cols);
        }
        return cinemaInfo;
    }

    public boolean isAvailable(int row, int col) {
        return getCinemaInfo().getSeats().contains(new Seat(row, col));
    }

    public Seat purchase(int row, int col, String token) {
        Seat seat = new Seat(row, col);
        if (getCinemaInfo().getSeats().remove(seat)) {
            soldSeats.put(token, seat);
        }
        return seat;
    }

    public boolean seatExists(int row, int col) {
        return row > 0 && row <= rows && col > 0 && col <= cols;
    }

    public Seat makeSeatAvailable(String token) {
        if (soldSeats.containsKey(token)) {
            Seat seat = soldSeats.remove(token);
            cinemaInfo.getSeats().add(seat);
            return seat;
        }
        return null;
    }

    public StatsResponse getStats() {
        int income = soldSeats.values().stream().mapToInt(Seat::getPrice).sum();
        int purchased = soldSeats.size();
        int available = 81 - purchased;

        return new StatsResponse(income, available, purchased);
    }
}
