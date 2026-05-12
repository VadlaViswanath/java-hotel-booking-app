package com.primesoft.javaTraining.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.primesoft.javaTraining.entity.Property;
import com.primesoft.javaTraining.service.PropertyService;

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
