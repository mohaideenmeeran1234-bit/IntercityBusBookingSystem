package com.busbooking.intercitybusbookingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busbooking.intercitybusbookingsystem.entity.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

}