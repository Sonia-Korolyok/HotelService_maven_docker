package hotel.interfaces;

import hotel.models.RoomType;

import java.io.IOException;
import java.util.Map;

public interface IRoomTypeFileService {
    void saveRoomTypes(Map<String, RoomType> roomTypes, String fileName) throws IOException;
    Map<String, RoomType> loadRoomTypes(String fileName) throws IOException;
}
