// package com.example.Entity;

// import jakarta.persistence.*;

// @Entity
// @Inheritance(strategy = InheritanceType.SINGLE_TABLE)   // Single Table Inheritance
// @DiscriminatorColumn(name = "person_type", discriminatorType = DiscriminatorType.STRING)
// public abstract class Person {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private String name;

//     // getters & setters
//     public Long getId() { return id; }
//     public void setId(Long id) { this.id = id; }

//     public String getName() { return name; }
//     public void setName(String name) { this.name = name; }
// }

