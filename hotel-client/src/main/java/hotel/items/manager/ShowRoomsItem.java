package hotel.items.manager;

import hotel.HotelApplContext;
import hotel.items.HotelItem;

import java.util.ArrayList;

public class ShowRoomsItem extends HotelItem {
    public ShowRoomsItem(HotelApplContext context) {
        super(context);
    }

    @Override
    public String displayName() {
        return "Show rooms";
    }

    @Override
    public void perform() {
        showRooms(new ArrayList<>(hotelService.getRooms().values()), "No rooms found");
    }
}
