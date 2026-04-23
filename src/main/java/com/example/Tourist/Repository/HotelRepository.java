package com.example.Tourist.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Tourist.Modal.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Integer>{

}