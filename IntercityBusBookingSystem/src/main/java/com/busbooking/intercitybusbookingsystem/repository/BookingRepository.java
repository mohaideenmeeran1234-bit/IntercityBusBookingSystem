package com.busbooking.intercitybusbookingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busbooking.intercitybusbookingsystem.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

}
