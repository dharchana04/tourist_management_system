package com.example.Tourist.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Tourist.Modal.TourPackage;
import com.example.Tourist.Repository.TourPackageRepository;

@Service
public class TourPackageService {

    private final TourPackageRepository repo;

    public TourPackageService(TourPackageRepository repo){
        this.repo = repo;
    }

    public TourPackage createTourPackage(TourPackage pack){
        return repo.save(pack);
    }

    public List<TourPackage> getAll(){
        return repo.findAll();
    }

    public Optional<TourPackage> getTourPackageById(Integer id){
        return repo.findById(id);
    }

    public void deletingAll(){
        repo.deleteAll();
    }

    public void deletingIdValue(Integer id){
        repo.deleteById(id);
    }

    public TourPackage updateByID(Integer id, TourPackage pack){
        TourPackage existing = repo.findById(id).orElse(null);

        if(existing == null){
            return null;
        }else{
            existing.setPackageName(pack.getPackageName());
            existing.setDestination(pack.getDestination());
            existing.setDuration(pack.getDuration());
            existing.setPrice(pack.getPrice());
            existing.setDescription(pack.getDescription());

            return repo.save(existing);
        }
    }
}