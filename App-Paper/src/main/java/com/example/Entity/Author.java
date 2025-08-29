// package com.example.Entity;

// import jakarta.persistence.*;
// import java.util.List;
// import com.fasterxml.jackson.annotation.JsonIgnore;

// @Entity
// @Table(name = "author_details")
// public class Author {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private int authorId;

//     private String name;
//     private String email;

//     @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
//     @JsonIgnore // Prevent infinite loop
//     private List<Paper> papers;

//     public Author() {}
//     public Author(String name, String email) {
//         this.name = name;
//         this.email = email;
//     }

//     // Getters and Setters
//     public int getAuthorId() { return authorId; }
//     public void setAuthorId(int authorId) { this.authorId = authorId; }
//     public String getName() { return name; }
//     public void setName(String name) { this.name = name; }
//     public String getEmail() { return email; }
//     public void setEmail(String email) { this.email = email; }
//     public List<Paper> getPapers() { return papers; }
//     public void setPapers(List<Paper> papers) { this.papers = papers; }
// }

// package com.example.Entity;
// import jakarta.persistence.*;

// @Entity
// @DiscriminatorValue("AUTHOR")   // stored in "person_type" column
// public class Author extends Person {

//     private String fieldOfExpertise;

//     // getters & setters
//     public String getFieldOfExpertise() { return fieldOfExpertise; }
//     public void setFieldOfExpertise(String fieldOfExpertise) { this.fieldOfExpertise = fieldOfExpertise; }
// }



