package com.busreservation.dto;

import java.util.ArrayList;
import java.util.List;

import com.busreservation.entity.Journey;
import com.busreservation.entity.JourneyBooking;

import lombok.Data;

@Data
public class JourneyResponseDto extends CommonApiResponse {
	
	private List<Journey> journeys = new ArrayList<>();
	
	private List<JourneyBooking> journeyBookings = new ArrayList<>();

	public List<Journey> getJourneys() {
		return journeys;
	}

	public void setJourneys(List<Journey> journeys) {
		this.journeys = journeys;
	}

	public List<JourneyBooking> getJourneyBookings() {
		return journeyBookings;
	}

	public void setJourneyBookings(List<JourneyBooking> journeyBookings) {
		this.journeyBookings = journeyBookings;
	}

	public JourneyResponseDto(String responseMessage, boolean isSuccess, List<Journey> journeys,
			List<JourneyBooking> journeyBookings) {
		super(responseMessage, isSuccess);
		this.journeys = journeys;
		this.journeyBookings = journeyBookings;
	}

	public JourneyResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public JourneyResponseDto(String responseMessage, boolean isSuccess) {
		super(responseMessage, isSuccess);
		// TODO Auto-generated constructor stub
	}

	

}
