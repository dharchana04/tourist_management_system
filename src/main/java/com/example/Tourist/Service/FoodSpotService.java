package com.example.Tourist.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Tourist.Modal.FoodSpot;
import com.example.Tourist.Repository.FoodSpotRepository;

@Service
public class FoodSpotService {

    private final FoodSpotRepository repo;

    public FoodSpotService(FoodSpotRepository repo){
        this.repo = repo;
    }

    public FoodSpot createFoodSpot(FoodSpot food){
        return repo.save(food);
    }

    public List<FoodSpot> getAll(){
        return repo.findAll();
    }

    public Optional<FoodSpot> getFoodSpotById(Integer id){
        return repo.findById(id);
    }

    public void deletingAll(){
        repo.deleteAll();
    }

    public void deletingIdValue(Integer id){
        repo.deleteById(id);
    }

    public FoodSpot updateByID(Integer id, FoodSpot food){
        FoodSpot existing = repo.findById(id).orElse(null);

        if(existing == null){
            return null;
        }else{
            existing.setName(food.getName());
            existing.setLocation(food.getLocation());
            existing.setSpecialFood(food.getSpecialFood());
            existing.setRating(food.getRating());

            return repo.save(existing);
        }
    }
}