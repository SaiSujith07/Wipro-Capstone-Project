package com.busreservation.dto;

import java.util.ArrayList;
import java.util.List;

import com.busreservation.entity.JourneyBooking;

import lombok.Data;

@Data
public class JourneyBookingResponseDto extends CommonApiResponse {
	
	private List<JourneyBooking> bookings = new ArrayList<>();

	public List<JourneyBooking> getBookings() {
		return bookings;
	}

	public void setBookings(List<JourneyBooking> bookings) {
		this.bookings = bookings;
	}

	public JourneyBookingResponseDto(String responseMessage, boolean isSuccess, List<JourneyBooking> bookings) {
		super(responseMessage, isSuccess);
		this.bookings = bookings;
	}

	public JourneyBookingResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public JourneyBookingResponseDto(String responseMessage, boolean isSuccess) {
		super(responseMessage, isSuccess);
		// TODO Auto-generated constructor stub
	}

}
