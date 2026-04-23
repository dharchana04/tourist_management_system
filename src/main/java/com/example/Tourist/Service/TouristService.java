package com.example.Tourist.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Tourist.Modal.Tourist;
import com.example.Tourist.Repository.TouristRepository;

@Service
public class TouristService {
    private final TouristRepository repo;

    public TouristService(TouristRepository repo){
        this.repo = repo;
    }

    public Tourist createTourist(Tourist Tourist){
        return repo.save(Tourist);
    }

    public List<Tourist> getAll(){
        return repo.findAll();
    }

    public Optional<Tourist> getTouristById(Integer id) {
       return repo.findById(id);
    }
    public void deletingAll(){
        repo.deleteAll();
    }

     public void deletingIdValue(Integer id){
        repo.deleteById(id);
    }
       public Tourist updateByID(Integer id, Tourist tourist){
        Tourist existing = repo.findById(id).orElse(null);

        if(existing == null){
            return null;
        }else{
            existing.setName(tourist.getName());
            existing.setAge(tourist.getAge());
            existing.setEmail(tourist.getEmail());
            existing.setPhone(tourist.getPhone());

            return repo.save(existing);
        }
    } 
    }   
