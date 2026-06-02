package hotel.interfaces;

import hotel.models.Booking;

import java.io.IOException;
import java.util.Map;

public interface IBookingFileService {
    void saveBookings(Map<Integer, Booking> bookings, String fileName) throws IOException;
    Map<Integer, Booking> loadBookings(String fileName) throws IOException, ClassNotFoundException;
}
