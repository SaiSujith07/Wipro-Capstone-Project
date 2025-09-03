package com.busreservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.busreservation.entity.BusStop;

@Repository
public interface BusStopRepository  extends JpaRepository<BusStop, Integer>{

}
