package com.example.Tourist.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Tourist.Modal.Review;

public interface ReviewRepository extends JpaRepository<Review, Integer>{

}