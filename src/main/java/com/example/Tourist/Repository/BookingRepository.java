package com.example.Tourist.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Tourist.Modal.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer>{

}