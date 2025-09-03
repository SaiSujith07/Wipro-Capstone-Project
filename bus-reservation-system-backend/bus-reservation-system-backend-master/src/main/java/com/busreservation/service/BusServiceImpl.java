package com.busreservation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busreservation.entity.Bus;
import com.busreservation.repository.BusRepository;


@Service
public class BusServiceImpl implements BusService {
	
	@Autowired
	private BusRepository busRepo;

	@Override
	public Bus add(Bus bus) {
		// TODO Auto-generated method stub
		return busRepo.save(bus);
	}

	@Override
	public Bus getById(int id) {
		// TODO Auto-generated method stub
		return busRepo.findById(id).get();
	}

	@Override
	public List<Bus> getAll() {
		// TODO Auto-generated method stub
		return busRepo.findAll();
	}

}
