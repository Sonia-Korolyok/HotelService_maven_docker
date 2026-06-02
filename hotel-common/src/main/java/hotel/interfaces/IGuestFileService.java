package hotel.interfaces;

import hotel.models.Guest;

import java.io.IOException;
import java.util.Map;

public interface IGuestFileService {
    void saveGuests(Map<Integer, Guest> guests, String fileName) throws IOException;
    Map<Integer, Guest> loadGuests(String fileName) throws IOException, ClassNotFoundException;
}
