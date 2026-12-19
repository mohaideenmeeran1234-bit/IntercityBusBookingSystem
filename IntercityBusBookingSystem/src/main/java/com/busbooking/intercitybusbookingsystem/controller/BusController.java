package com.busbooking.intercitybusbookingsystem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


import org.springframework.web.bind.annotation.*;

import com.busbooking.intercitybusbookingsystem.entity.Bus;
import com.busbooking.intercitybusbookingsystem.service.BusService;

@RestController
@RequestMapping("/api/buses")
public class BusController {
	
	private final BusService busService;
	public BusController(BusService busService) {
		this.busService = busService;
	}
	
	@PostMapping
	public Bus addBus(@RequestBody Bus bus) {
		return busService.addBus(bus);
	}
	
	@GetMapping
	public List<Bus> getAllBuses(){
		return busService.getAllBuses();
	}
	
	@GetMapping("/{id}")
	public Bus getBusById(@PathVariable Long id) {
		return busService.getBusById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bus not found"));
	}
	
	@PutMapping("/{id}")
	public Bus updateBus(@PathVariable Long id, @RequestBody Bus bus) {
		return busService.updateBus(id, bus);
	}
	
	@DeleteMapping("/{id}")
	public String deleteBus(@PathVariable Long id) {
		busService.deleteBus(id);
		return "Bus deleted Successfully";
	}
	
}
