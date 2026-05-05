package com.primesoft.javaTraining.service;

import com.primesoft.javaTraining.entity.Property;
import com.primesoft.javaTraining.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyService {

    @Autowired
    private PropertyRepository repo;

    public Property save(Property property) {
        return repo.save(property);
    }

    public List<Property> getAll() {
        return repo.findAll();
    }
}
