// package com.example.Entity;

// import jakarta.persistence.*;

// import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// @Entity
// @Table(name = "paper_details")
// public class PaperDetails {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private int id;

//     private String doi;
//     private String conferenceName;
//     private String publicationDate;

//     @OneToOne
//     @JoinColumn(name = "paper_id", unique = true)
//     @JsonIgnoreProperties("paperDetails")
//     private Paper paper;

//     public PaperDetails() {}

//     public PaperDetails(String doi, String conferenceName, String publicationDate) {
//         this.doi = doi;
//         this.conferenceName = conferenceName;
//         this.publicationDate = publicationDate;
//     }

//     // Getters and Setters
//     public int getId() { return id; }
//     public void setId(int id) { this.id = id; }

//     public String getDoi() { return doi; }
//     public void setDoi(String doi) { this.doi = doi; }

//     public String getConferenceName() { return conferenceName; }
//     public void setConferenceName(String conferenceName) { this.conferenceName = conferenceName; }

//     public String getPublicationDate() { return publicationDate; }
//     public void setPublicationDate(String publicationDate) { this.publicationDate = publicationDate; }

//     public Paper getPaper() { return paper; }
//     public void setPaper(Paper paper) { this.paper = paper; }
// }
