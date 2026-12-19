package com.busbooking.intercitybusbookingsystem.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.busbooking.intercitybusbookingsystem.entity.Route;

public interface RouteRepository extends JpaRepository<Route, Long> {

}