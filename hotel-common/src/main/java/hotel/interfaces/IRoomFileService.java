package hotel.interfaces;

import hotel.models.Room;

import java.io.IOException;
import java.util.Map;

public interface IRoomFileService {
    void saveRooms(Map<Integer, Room> rooms, String fileName) throws IOException;
    Map<Integer, Room> loadRooms(String fileName) throws IOException, ClassNotFoundException;
}
