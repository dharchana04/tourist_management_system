package com.example.Tourist.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Tourist.Modal.Booking;
import com.example.Tourist.Repository.BookingRepository;

@Service
public class BookingService {

    private final BookingRepository repo;

    public BookingService(BookingRepository repo){
        this.repo = repo;
    }

    public Booking createBooking(Booking booking){
        return repo.save(booking);
    }

    public List<Booking> getAll(){
        return repo.findAll();
    }

    public Optional<Booking> getBookingById(Integer id){
        return repo.findById(id);
    }

    public void deletingAll(){
        repo.deleteAll();
    }

    public void deletingIdValue(Integer id){
        repo.deleteById(id);
    }

    public Booking updateByID(Integer id, Booking booking){
        Booking existing = repo.findById(id).orElse(null);

        if(existing == null){
            return null;
        }else{
            existing.setTouristId(booking.getTouristId());
            existing.setPackageId(booking.getPackageId());
            existing.setBookingDate(booking.getBookingDate());
            existing.setNumberOfPeople(booking.getNumberOfPeople());
            existing.setTotalPrice(booking.getTotalPrice());

            return repo.save(existing);
        }
    }
}