package com.busreservation.dto;

import lombok.Data;

@Data
public class JourneySeatDetailsResponse extends CommonApiResponse {

	private int totalSeat;

	private int backSeats;

	private int middleSeats;

	private int frontSeats;

	private int backSeatsAvailable;

	private int middleSeatsAvailable;

	private int frontSeatsAvailable;
	
	private int backSeatsWaiting;

	private int middleSeatsWaiting;

	private int frontSeatsWaiting;

	public int getTotalSeat() {
		return totalSeat;
	}

	public void setTotalSeat(int totalSeat) {
		this.totalSeat = totalSeat;
	}

	public int getBackSeats() {
		return backSeats;
	}

	public void setBackSeats(int backSeats) {
		this.backSeats = backSeats;
	}

	public int getMiddleSeats() {
		return middleSeats;
	}

	public void setMiddleSeats(int middleSeats) {
		this.middleSeats = middleSeats;
	}

	public int getFrontSeats() {
		return frontSeats;
	}

	public void setFrontSeats(int frontSeats) {
		this.frontSeats = frontSeats;
	}

	public int getBackSeatsAvailable() {
		return backSeatsAvailable;
	}

	public void setBackSeatsAvailable(int backSeatsAvailable) {
		this.backSeatsAvailable = backSeatsAvailable;
	}

	public int getMiddleSeatsAvailable() {
		return middleSeatsAvailable;
	}

	public void setMiddleSeatsAvailable(int middleSeatsAvailable) {
		this.middleSeatsAvailable = middleSeatsAvailable;
	}

	public int getFrontSeatsAvailable() {
		return frontSeatsAvailable;
	}

	public void setFrontSeatsAvailable(int frontSeatsAvailable) {
		this.frontSeatsAvailable = frontSeatsAvailable;
	}

	public int getBackSeatsWaiting() {
		return backSeatsWaiting;
	}

	public void setBackSeatsWaiting(int backSeatsWaiting) {
		this.backSeatsWaiting = backSeatsWaiting;
	}

	public int getMiddleSeatsWaiting() {
		return middleSeatsWaiting;
	}

	public void setMiddleSeatsWaiting(int middleSeatsWaiting) {
		this.middleSeatsWaiting = middleSeatsWaiting;
	}

	public int getFrontSeatsWaiting() {
		return frontSeatsWaiting;
	}

	public void setFrontSeatsWaiting(int frontSeatsWaiting) {
		this.frontSeatsWaiting = frontSeatsWaiting;
	}

	public JourneySeatDetailsResponse(String responseMessage, boolean isSuccess, int totalSeat, int backSeats,
			int middleSeats, int frontSeats, int backSeatsAvailable, int middleSeatsAvailable, int frontSeatsAvailable,
			int backSeatsWaiting, int middleSeatsWaiting, int frontSeatsWaiting) {
		super(responseMessage, isSuccess);
		this.totalSeat = totalSeat;
		this.backSeats = backSeats;
		this.middleSeats = middleSeats;
		this.frontSeats = frontSeats;
		this.backSeatsAvailable = backSeatsAvailable;
		this.middleSeatsAvailable = middleSeatsAvailable;
		this.frontSeatsAvailable = frontSeatsAvailable;
		this.backSeatsWaiting = backSeatsWaiting;
		this.middleSeatsWaiting = middleSeatsWaiting;
		this.frontSeatsWaiting = frontSeatsWaiting;
	}

	public JourneySeatDetailsResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public JourneySeatDetailsResponse(String responseMessage, boolean isSuccess) {
		super(responseMessage, isSuccess);
		// TODO Auto-generated constructor stub
	}

}
