package com.busreservation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busreservation.entity.BusStop;
import com.busreservation.repository.BusStopRepository;

@Service
public class BusStopServiceImpl implements BusStopService {

	@Autowired
	private BusStopRepository busStopRepo;
	
	@Override
	public BusStop add(BusStop busStop) {
		// TODO Auto-generated method stub
		return busStopRepo.save(busStop);
	}

	@Override
	public BusStop getById(int id) {
		// TODO Auto-generated method stub
		return busStopRepo.findById(id).get();
	}

	@Override
	public List<BusStop> getAll() {
		// TODO Auto-generated method stub
		return busStopRepo.findAll();
	}

}
