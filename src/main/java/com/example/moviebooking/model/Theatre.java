package com.example.moviebooking.model;

import jakarta.persistence.*;

@Entity
public class Theatre {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String city;

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}
