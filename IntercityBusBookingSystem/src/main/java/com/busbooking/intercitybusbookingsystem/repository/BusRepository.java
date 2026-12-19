package com.busbooking.intercitybusbookingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.busbooking.intercitybusbookingsystem.entity.Bus;

public interface BusRepository extends JpaRepository <Bus, Long> {
	

}
