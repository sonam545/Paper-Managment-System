// package com.example.Entity;

// import jakarta.persistence.*;
// import java.util.ArrayList;
// import java.util.List;

// import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// @Entity
// @Table(name = "papers")
// public class Paper {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private int paperId;

//     @ManyToOne
//     @JoinColumn(name = "author_id", nullable = false)
//     @JsonIgnoreProperties("papers")
//     private Author author;

//     private String title;
//     private String details;
//     private String content;
//     private boolean acceptance;
//     private String topic;

//     @ManyToMany
//     @JoinTable(
//         name = "paper_coauthor",
//         joinColumns = @JoinColumn(name = "paper_id"),
//         inverseJoinColumns = @JoinColumn(name = "coauthor_id")
//     )
//     @JsonIgnoreProperties("papers")
//     private List<CoAuthor> coAuthors = new ArrayList<>();

//     @OneToOne(mappedBy = "paper", cascade = CascadeType.ALL)
//     @JsonIgnoreProperties("paper")
//     private PaperDetails paperDetails;

//     public Paper() {}
//     public Paper(Author author, String title, String details, String content, boolean acceptance, String topic) {
//         this.author = author;
//         this.title = title;
//         this.details = details;
//         this.content = content;
//         this.acceptance = acceptance;
//         this.topic = topic;
//     }

//     public int getPaperId() { return paperId; }
//     public void setPaperId(int paperId) { this.paperId = paperId; }
//     public Author getAuthor() { return author; }
//     public void setAuthor(Author author) { this.author = author; }
//     public String getTitle() { return title; }
//     public void setTitle(String title) { this.title = title; }
//     public String getDetails() { return details; }
//     public void setDetails(String details) { this.details = details; }
//     public String getContent() { return content; }
//     public void setContent(String content) { this.content = content; }
//     public boolean isAcceptance() { return acceptance; }
//     public void setAcceptance(boolean acceptance) { this.acceptance = acceptance; }
//     public String getTopic() { return topic; }
//     public void setTopic(String topic) { this.topic = topic; }
//     public List<CoAuthor> getCoAuthors() { return coAuthors; }

//     public void setCoAuthors(List<CoAuthor> coAuthors) {
//         this.coAuthors = coAuthors;
//     }
//     public PaperDetails getPaperDetails() { return paperDetails; }

//     public void setPaperDetails(PaperDetails paperDetails) {
//         this.paperDetails = paperDetails;
//         if (paperDetails != null) {
//             paperDetails.setPaper(this); // maintain bidirectional link
//         }
//     }
// }
