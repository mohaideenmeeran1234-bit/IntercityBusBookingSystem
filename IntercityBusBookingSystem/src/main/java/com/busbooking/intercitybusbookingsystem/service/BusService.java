package com.busbooking.intercitybusbookingsystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.busbooking.intercitybusbookingsystem.entity.Bus;
import com.busbooking.intercitybusbookingsystem.repository.BusRepository;

@Service
public class BusService {
	
	private final BusRepository busRepository;
	
	public BusService(BusRepository busRepository) {
		this.busRepository = busRepository;
	}
	
	public Bus addBus(Bus bus) {
		return busRepository.save(bus);
	}
	
	public List<Bus> getAllBuses(){
		return busRepository.findAll();
	}
	
	public Optional<Bus> getBusById(Long id){
		return busRepository.findById(id);
	}
	
	public Bus updateBus(Long id, Bus updatedBus) {
		
		Bus existingBus = busRepository.findById(id).orElseThrow( () -> new RuntimeException("Bus not found"));
		
		existingBus.setBusName(updatedBus.getBusName());
		existingBus.setBusNumber(updatedBus.getBusNumber());
		existingBus.setBusType(updatedBus.getBusType());
		existingBus.setTotalSeats(updatedBus.getTotalSeats());
		
		return busRepository.save(existingBus);		
	}
	
	public void deleteBus(Long id) {
		busRepository.deleteById(id);
	}
	
}
