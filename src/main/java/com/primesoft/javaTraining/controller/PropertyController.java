package com.primesoft.javaTraining.controller;

import com.primesoft.javaTraining.entity.Property;
import com.primesoft.javaTraining.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/properties")
public class PropertyController {

    @Autowired
    private PropertyService service;

    @PostMapping
    public Property create(@RequestBody Property property) {
        return service.save(property);
    }

    @GetMapping
    public List<Property> getAll() {
        return service.getAll();
    }
}