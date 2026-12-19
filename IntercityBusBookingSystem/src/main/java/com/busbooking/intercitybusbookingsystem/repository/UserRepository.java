package com.busbooking.intercitybusbookingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.busbooking.intercitybusbookingsystem.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}