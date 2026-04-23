package com.example.Tourist.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Tourist.Modal.Hotel;
import com.example.Tourist.Repository.HotelRepository;

@Service
public class HotelService {

    private final HotelRepository repo;

    public HotelService(HotelRepository repo){
        this.repo = repo;
    }

    public Hotel createHotel(Hotel hotel){
        return repo.save(hotel);
    }

    public List<Hotel> getAll(){
        return repo.findAll();
    }

    public Optional<Hotel> getHotelById(Integer id){
        return repo.findById(id);
    }

    public void deletingAll(){
        repo.deleteAll();
    }

    public void deletingIdValue(Integer id){
        repo.deleteById(id);
    }

    public Hotel updateByID(Integer id, Hotel hotel){
        Hotel existing = repo.findById(id).orElse(null);

        if(existing == null){
            return null;
        }else{
            existing.setName(hotel.getName());
            existing.setLocation(hotel.getLocation());
            existing.setPricePerNight(hotel.getPricePerNight());
            existing.setRating(hotel.getRating());
            existing.setFacilities(hotel.getFacilities());

            return repo.save(existing);
        }
    }
}