package main;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ReservationSystem {
    private final List<Hotel> hotels;

    public ReservationSystem(List<Hotel> hotels) {
        this.hotels = hotels;
    }

    public Optional<Hotel> findCheapestHotel() {
        if (hotels == null || hotels.isEmpty()) return Optional.empty();
        Hotel best = hotels.get(0);
        double bestRate = best.getRate();
        for (int i = 1; i < hotels.size(); i++) {
            Hotel h = hotels.get(i);
            double r = h.getRate();
            if (r < bestRate) {
                best = h;
                bestRate = r;
            }
        }
        return Optional.of(best);
    }

}
