package com.busreservation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busreservation.entity.BusStop;
import com.busreservation.entity.Journey;
import com.busreservation.repository.JourneyRepository;

@Service
public class JourneyServiceImpl implements JourneyService {
	
	@Autowired
	private JourneyRepository journeyRepo;

	@Override
	public Journey add(Journey journey) {
		// TODO Auto-generated method stub
		return journeyRepo.save(journey);
	}

	@Override
	public Journey getById(int id) {
		// TODO Auto-generated method stub
		return journeyRepo.findById(id).get();
	}

	@Override
	public List<Journey> getAll() {
		// TODO Auto-generated method stub
		return journeyRepo.findAll();
	}

	@Override
	public List<Journey> getByDepartureBusStopAndArrivalBusStopAndDepartureTimeBetweenAndStatusNotIn(
			BusStop departureBusStop, BusStop arrivalBusStop, String startTime, String endTime, List<String> status) {
		// TODO Auto-generated method stub
		return journeyRepo.findByDepartureBusStopAndArrivalBusStopAndDepartureTimeBetweenAndStatusNotIn(departureBusStop, arrivalBusStop, startTime, endTime, status);
	}

	@Override
	public List<Journey> getByDepartureTimeGreaterThanEqualAndStatusNotIn(String departureTime, List<String> status) {
		// TODO Auto-generated method stub
		return journeyRepo.findByDepartureTimeGreaterThanEqualAndStatusNotIn(departureTime, status);
	}

	

}
