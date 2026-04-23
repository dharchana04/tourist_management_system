package com.example.Tourist.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.*;

import com.example.Tourist.Modal.Review;
import com.example.Tourist.Service.ReviewService;

@RestController
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService review;

    public ReviewController(ReviewService review){
        this.review = review;
    }

    @PostMapping("/review")
    public Review createReview(@RequestBody Review reviews){
        return review.createReview(reviews);
    }

    @GetMapping("/reviews")
    public List<Review> getAllReviews(){
        return review.getAll();
    }

    @GetMapping("/reviews/{id}")
    public Optional<Review> getReviewById(@PathVariable Integer id){
        return review.getReviewById(id);
    }

    @DeleteMapping("/review")
    public String deletingAllReviews(){
        review.deletingAll();
        return "Deleted all reviews successfully...";
    }

    @DeleteMapping("/review/{id}")
    public String deleteId(@PathVariable Integer id){
        review.deletingIdValue(id);
        return "Deleted review successfully...";
    }

    @PutMapping("/review/{id}")
    public Review updateReview(@PathVariable Integer id, @RequestBody Review reviews){
        return review.updateByID(id, reviews);
    }
}