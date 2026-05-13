package com.primesoft.javaTraining.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double rating;
    private String comment;

    @ManyToOne
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private User user;

    @ManyToOne
    @JsonIgnore
    private Property property;

    @JsonProperty("property")
    public PropertyRef getPropertyRef() {
        if (property == null) {
            return null;
        }
        return new PropertyRef(property.getId());
    }

    public static class PropertyRef {

        public final Long id;

        public PropertyRef(Long id) {
            this.id = id;
        }

        public Long getId() {
            return id;
        }
    }
}
