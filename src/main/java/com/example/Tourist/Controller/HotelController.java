package com.example.Tourist.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.*;

import com.example.Tourist.Modal.Hotel;
import com.example.Tourist.Service.HotelService;

@RestController
@RequestMapping("/api")
public class HotelController {

    private final HotelService hotel;

    public HotelController(HotelService hotel){
        this.hotel = hotel;
    }

    @PostMapping("/hotel")
    public Hotel createHotel(@RequestBody Hotel hotels){
        return hotel.createHotel(hotels);
    }

    @GetMapping("/hotels")
    public List<Hotel> getAllHotels(){
        return hotel.getAll();
    }

    @GetMapping("/hotels/{id}")
    public Optional<Hotel> getHotelById(@PathVariable Integer id){
        return hotel.getHotelById(id);
    }

    @DeleteMapping("/hotel")
    public String deletingAllHotels(){
        hotel.deletingAll();
        return "Deleted all hotels successfully...";
    }

    @DeleteMapping("/hotel/{id}")
    public String deleteId(@PathVariable Integer id){
        hotel.deletingIdValue(id);
        return "Deleted hotel successfully...";
    }

    @PutMapping("/hotel/{id}")
    public Hotel updateHotel(@PathVariable Integer id, @RequestBody Hotel hotels){
        return hotel.updateByID(id, hotels);
    }
}