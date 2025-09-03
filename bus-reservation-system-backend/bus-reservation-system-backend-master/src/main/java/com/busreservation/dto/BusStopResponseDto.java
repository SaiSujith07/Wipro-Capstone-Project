package com.busreservation.dto;

import java.util.ArrayList;
import java.util.List;

import com.busreservation.entity.BusStop;

import lombok.Data;

@Data
public class BusStopResponseDto extends CommonApiResponse {

	private List<BusStop> busStops = new ArrayList<>();

	public List<BusStop> getBusStops() {
		return busStops;
	}

	public void setBusStops(List<BusStop> busStops) {
		this.busStops = busStops;
	}

	public BusStopResponseDto(String responseMessage, boolean isSuccess, List<BusStop> busStops) {
		super(responseMessage, isSuccess);
		this.busStops = busStops;
	}

	public BusStopResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BusStopResponseDto(String responseMessage, boolean isSuccess) {
		super(responseMessage, isSuccess);
		// TODO Auto-generated constructor stub
	}
	
}
