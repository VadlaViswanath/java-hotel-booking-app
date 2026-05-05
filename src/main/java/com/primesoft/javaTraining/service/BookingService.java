package com.primesoft.javaTraining.service;

import com.primesoft.javaTraining.entity.Booking;
import com.primesoft.javaTraining.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private BookingRepository repo;

    public Booking save(Booking booking) {
        return repo.save(booking);
    }

    public Page<Booking> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }
}
