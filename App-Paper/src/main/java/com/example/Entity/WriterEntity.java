package com.example.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "writer_entity")
public class WriterEntity extends BaseEntity {

    private String expertiseArea;

    // getters and setters
    public String getExpertiseArea() {
        return expertiseArea;
    }

    public void setExpertiseArea(String expertiseArea) {
        this.expertiseArea = expertiseArea;
    }
}
