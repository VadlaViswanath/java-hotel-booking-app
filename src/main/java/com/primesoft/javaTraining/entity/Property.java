package com.primesoft.javaTraining.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String location;
    private double pricePerNight;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User owner;

    @OneToMany(mappedBy = "property")
    @JsonIgnore
    private List<Booking> bookings;

    @OneToMany(mappedBy = "property", fetch = FetchType.EAGER)
    private List<Review> reviews;

}
