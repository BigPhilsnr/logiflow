package com.logiflow.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "warehouses")
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotBlank
    @Size(max = 200)
    private String location;

    @Min(0)
    private Integer capacity;

    @Size(max = 100)
    private String manager;

    // Constructors
    public Warehouse() {}

    public Warehouse(String name, String location, Integer capacity, String manager) {
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.manager = manager;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public String getManager() { return manager; }
    public void setManager(String manager) { this.manager = manager; }
}