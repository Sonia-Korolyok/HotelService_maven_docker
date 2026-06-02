package hotel;


import cli.*;
import hotel.interfaces.IHotelAnalyticsService;
import hotel.interfaces.IHotelService;
import hotel.items.accountant.ShowAllStatisticsItem;
import hotel.items.accountant.ShowBookingsByCheckInItem;
import hotel.items.accountant.ShowMostPopularRoomForRangeAgeItem;
import hotel.items.accountant.ShowOccupancyForDateItem;
import hotel.items.guest.*;
import hotel.items.manager.*;
import hotel.menu.BackItem;
import hotel.menu.SaveAndExitItem;
import hotel.proxy.HotelTCPProxy;

public class HotelApplClient {
    private static final String DEFAULT_HOST = "localhost";
    private static final String DEFAULT_PORT = "2050";
    private static final String DATE_FORMAT = "yyyy-MM-dd";

    public static void main(String[] args) {
        try {
            String host = System.getenv().getOrDefault("HOST", DEFAULT_HOST);
            int port = Integer.parseInt(System.getenv().getOrDefault("PORT", DEFAULT_PORT));
            Inputoutput inOut = new ConsoleInputOutput();
            HotelTCPProxy proxy = new HotelTCPProxy(host, port);
            IHotelService hotelService = proxy;
            IHotelAnalyticsService analyticsService = proxy;


            HotelApplContext contex = new HotelApplContext(inOut, hotelService, analyticsService, DATE_FORMAT);

            Menu menu = new Menu(getMainMenuItems(contex), inOut);
            menu.runMenu();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Item[] getMainMenuItems(HotelApplContext contex) {

        return new Item[]{new SubmenuItem("Guest", contex.getInOut(), getGuestItems(contex)),
                new SubmenuItem("Manager", contex.getInOut(), getManagerItems(contex)),
                new SubmenuItem("Accountant", contex.getInOut(), getAccountantItems(contex)),
                new SaveAndExitItem(contex)};
    }

    private static Item[] getAccountantItems(HotelApplContext contex) {

        return new Item[]{new ShowAllStatisticsItem(contex), new ShowBookingsByCheckInItem(contex),
                new ShowMostPopularRoomForRangeAgeItem(contex), new ShowOccupancyForDateItem(contex), new BackItem()};
    }

    private static Item[] getManagerItems(HotelApplContext contex) {

        return new Item[]{new AddGuestItem(contex), new AddRoomItem(contex), new AddRoomTypeItem(contex),
                new RemoveBookingItem(contex), new RemoveGuestItem(contex), new RemoveRoomItem(contex),
                new RemoveRoomTypeItem(contex), new ShowBookingsItem(contex), new ShowGuestsItem(contex),
                new ShowRoomsItem(contex), new ShowRoomTypesItem(contex), new BackItem()};
    }

    private static Item[] getGuestItems(HotelApplContext contex) {

        return new Item[]{new RegisterGuestItem(contex), new ShowAvailableRoomsItem(contex),
                new CreateBookingItem(contex), new CancelMyBookingItem(contex), new ShowMyBookingsItem(contex),
                new BackItem()

        };
    }


}