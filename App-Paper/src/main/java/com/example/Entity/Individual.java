package com.example.Entity;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS) // Table-per-concrete-class
public abstract class Individual {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // AUTO is required here
    private Long id;

    private String name;

    // getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
