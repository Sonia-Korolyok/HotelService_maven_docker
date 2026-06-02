package hotel.items.manager;

import hotel.HotelApplContext;
import hotel.items.HotelItem;

import java.util.Comparator;

public class ShowRoomTypesItem extends HotelItem {
    public ShowRoomTypesItem(HotelApplContext context) {
        super(context);
    }

    @Override
    public String displayName() {
        return "Show room types";
    }

    @Override
    public void perform() {
        if (hotelService.getRoomTypes().isEmpty()) {
            inOut.outputlLine("No room types found");
            return;
        }
        hotelService.getRoomTypes().values().stream()
                .sorted(Comparator.comparing(type -> type.getName().toLowerCase()))
                .forEach(inOut::outputlLine);
    }
}
