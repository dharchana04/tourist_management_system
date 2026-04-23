package com.example.Tourist.Controller;
import java.util.List;
import java.util.Optional;
import org.springframework.web.bind.annotation.*;
import com.example.Tourist.Modal.Tourist;
import com.example.Tourist.Service.TouristService;
@RestController
@RequestMapping("/api")
public class TouristController {
    private final TouristService tour;

    public TouristController(TouristService tour){
        this.tour = tour;
    }

    @PostMapping("/tourist")
    public Tourist createTourist(@RequestBody Tourist tourist){
        return tour.createTourist(tourist);
    }

    @GetMapping("/tourists")
    public List<Tourist> getAllTourist(){
        return tour.getAll();
    }

    @GetMapping("/tourists/{id}")
    public Optional<Tourist> getTouristById(@PathVariable Integer id){
        return tour.getTouristById(id);
    }
     
     @DeleteMapping("/tourist")
    public String deletingAllTourist(){
        tour.deletingAll();
        return "Deleted all successfully...";
    }

     @DeleteMapping("/tourist/{id}")
    public String deleteId(@PathVariable Integer id){
        tour.deletingIdValue(id);
        return "Delete id value successfully...";
    }
    
     @PutMapping("/tourist/{id}")
    public Tourist updateTourist(@PathVariable Integer id, @RequestBody Tourist tourist){
        return tour.updateByID(id, tourist);
    }
}

