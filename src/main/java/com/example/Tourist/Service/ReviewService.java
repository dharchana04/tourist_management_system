package com.example.Tourist.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Tourist.Modal.Review;
import com.example.Tourist.Repository.ReviewRepository;

@Service
public class ReviewService {

    private final ReviewRepository repo;

    public ReviewService(ReviewRepository repo){
        this.repo = repo;
    }

    public Review createReview(Review review){
        return repo.save(review);
    }

    public List<Review> getAll(){
        return repo.findAll();
    }

    public Optional<Review> getReviewById(Integer id){
        return repo.findById(id);
    }

    public void deletingAll(){
        repo.deleteAll();
    }

    public void deletingIdValue(Integer id){
        repo.deleteById(id);
    }

    public Review updateByID(Integer id, Review review){
        Review existing = repo.findById(id).orElse(null);

        if(existing == null){
            return null;
        }else{
            existing.setTouristId(review.getTouristId());
            existing.setPackageId(review.getPackageId());
            existing.setRating(review.getRating());
            existing.setComment(review.getComment());

            return repo.save(existing);
        }
    }
}