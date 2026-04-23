package com.example.Tourist.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.*;

import com.example.Tourist.Modal.TourPackage;
import com.example.Tourist.Service.TourPackageService;

@RestController
@RequestMapping("/api")
public class TourPackageController {

    private final TourPackageService tourPackage;

    public TourPackageController(TourPackageService tourPackage){
        this.tourPackage = tourPackage;
    }

    @PostMapping("/tourpackage")
    public TourPackage createTourPackage(@RequestBody TourPackage pack){
        return tourPackage.createTourPackage(pack);
    }

    @GetMapping("/tourpackages")
    public List<TourPackage> getAllTourPackages(){
        return tourPackage.getAll();
    }

    @GetMapping("/tourpackages/{id}")
    public Optional<TourPackage> getTourPackageById(@PathVariable Integer id){
        return tourPackage.getTourPackageById(id);
    }

    @DeleteMapping("/tourpackage")
    public String deletingAllTourPackages(){
        tourPackage.deletingAll();
        return "Deleted all tour packages successfully...";
    }

    @DeleteMapping("/tourpackage/{id}")
    public String deleteId(@PathVariable Integer id){
        tourPackage.deletingIdValue(id);
        return "Deleted tour package successfully...";
    }

    @PutMapping("/tourpackage/{id}")
    public TourPackage updateTourPackage(@PathVariable Integer id, @RequestBody TourPackage pack){
        return tourPackage.updateByID(id, pack);
    }
}