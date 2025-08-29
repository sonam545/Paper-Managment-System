// package com.example.Entity;

// import jakarta.persistence.*;
// import java.util.List;
// import com.fasterxml.jackson.annotation.JsonIgnore;

// @Entity
// @Table(name = "co_authors")
// public class CoAuthor {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private int id;

//     private String name;

//     @ManyToMany(mappedBy = "coAuthors")
//     @JsonIgnore // Prevent infinite loop
//     private List<Paper> papers;

//     public CoAuthor() {}
//     public CoAuthor(String name) { this.name = name; }

//     public int getId() { return id; }
//     public void setId(int id) { this.id = id; }
//     public String getName() { return name; }
//     public void setName(String name) { this.name = name; }
//     public List<Paper> getPapers() { return papers; }
//     public void setPapers(List<Paper> papers) { this.papers = papers; }
// }
// package com.example.Entity;
// import jakarta.persistence.*;

// @Entity
// @DiscriminatorValue("COAUTHOR")
// public class CoAuthor extends Person {

//     private String institution;

//     // getters & setters
//     public String getInstitution() { return institution; }
//     public void setInstitution(String institution) { this.institution = institution; }
// }


