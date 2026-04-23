package com.example.Tourist.Controller;
import java.util.List;
import java.util.Optional;
import org.springframework.web.bind.annotation.*;
import com.example.Tourist.Modal.Booking;
import com.example.Tourist.Service.BookingService;

@RestController
@RequestMapping("/api")
public class BookingController {

    private final BookingService booking;

    public BookingController(BookingService booking){
        this.booking = booking;
    }

    @PostMapping("/booking")
    public Booking createBooking(@RequestBody Booking book){
        return booking.createBooking(book);
    }

    @GetMapping("/bookings")
    public List<Booking> getAllBookings(){
        return booking.getAll();
    }

    @GetMapping("/bookings/{id}")
    public Optional<Booking> getBookingById(@PathVariable Integer id){
        return booking.getBookingById(id);
    }

    @DeleteMapping("/booking")
    public String deletingAllBookings(){
        booking.deletingAll();
        return "Deleted all bookings successfully...";
    }

    @DeleteMapping("/booking/{id}")
    public String deleteId(@PathVariable Integer id){
        booking.deletingIdValue(id);
        return "Deleted booking id successfully...";
    }

    @PutMapping("/booking/{id}")
    public Booking updateBooking(@PathVariable Integer id, @RequestBody Booking book){
        return booking.updateByID(id, book);
    }
}