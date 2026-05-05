package com.primesoft.javaTraining.repository;

import com.primesoft.javaTraining.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {}
