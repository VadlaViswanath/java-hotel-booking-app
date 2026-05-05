package com.primesoft.javaTraining.repository;

import com.primesoft.javaTraining.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropertyRepository extends JpaRepository<Property, Long> {}
