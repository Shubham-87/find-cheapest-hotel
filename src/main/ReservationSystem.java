package main;

import java.util.NavigableSet;

public class ReservationSystem {
    private final NavigableSet<Hotel> hotels;

    public ReservationSystem(NavigableSet<Hotel> hotels) {
        this.hotels = hotels;
    }

    public Hotel findCheapestHotel() {
        return hotels.first();
    }
}
