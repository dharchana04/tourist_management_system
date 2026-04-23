package com.example.Tourist.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.*;

import com.example.Tourist.Modal.FoodSpot;
import com.example.Tourist.Service.FoodSpotService;

@RestController
@RequestMapping("/api")
public class FoodSpotController {

    private final FoodSpotService food;

    public FoodSpotController(FoodSpotService food){
        this.food = food;
    }

    @PostMapping("/foodspot")
    public FoodSpot createFoodSpot(@RequestBody FoodSpot foodspot){
        return food.createFoodSpot(foodspot);
    }

    @GetMapping("/foodspots")
    public List<FoodSpot> getAllFoodSpots(){
        return food.getAll();
    }

    @GetMapping("/foodspots/{id}")
    public Optional<FoodSpot> getFoodSpotById(@PathVariable Integer id){
        return food.getFoodSpotById(id);
    }

    @DeleteMapping("/foodspot")
    public String deletingAllFoodSpots(){
        food.deletingAll();
        return "Deleted all food spots successfully...";
    }

    @DeleteMapping("/foodspot/{id}")
    public String deleteId(@PathVariable Integer id){
        food.deletingIdValue(id);
        return "Deleted food spot successfully...";
    }

    @PutMapping("/foodspot/{id}")
    public FoodSpot updateFoodSpot(@PathVariable Integer id, @RequestBody FoodSpot foodspot){
        return food.updateByID(id, foodspot);
    }
}