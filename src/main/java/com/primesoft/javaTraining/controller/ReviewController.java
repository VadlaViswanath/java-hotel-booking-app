package com.primesoft.javaTraining.controller;

import com.primesoft.javaTraining.entity.Review;
import com.primesoft.javaTraining.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    private ReviewService service;

    @PostMapping
    public Review create(@RequestBody Review review) {
        return service.save(review);
    }
}