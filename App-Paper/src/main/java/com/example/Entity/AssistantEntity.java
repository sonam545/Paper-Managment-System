package com.example.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "assistant_entity")
public class AssistantEntity extends BaseEntity {

    private String university;

    // getters and setters
    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }
}
