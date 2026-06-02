package hotel;

import cli.Inputoutput;
import hotel.interfaces.IHotelAnalyticsService;
import hotel.interfaces.IHotelService;

public class HotelApplContext {
	private final Inputoutput inOut;
	private final IHotelService hotelService;
	private final IHotelAnalyticsService analyticsService;
	
	private final String dateFormat;

	public HotelApplContext(Inputoutput inOut, 
			IHotelService hotelService, 
			IHotelAnalyticsService analyticsService,
			String dateFormat) {

		this.inOut = inOut;
		this.hotelService = hotelService;
		this.analyticsService = analyticsService;
		this.dateFormat = dateFormat;
	}

	public Inputoutput getInOut() {
		return inOut;
	}

	public IHotelService getHotelService() {
		return hotelService;
	}

	public IHotelAnalyticsService getAnalyticsService() {
		return analyticsService;
	}

	public String getDateFormat() {
		return dateFormat;
	}

	

}
