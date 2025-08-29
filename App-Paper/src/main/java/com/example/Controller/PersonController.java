// package com.example.Controller;

// import com.example.Entity.Author;
// import com.example.Entity.CoAuthor;
// import com.example.Entity.Person;
// import com.example.Repository.PersonRepository;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/persons")
// public class PersonController {

//     private final PersonRepository personRepository;

//     public PersonController(PersonRepository personRepository) {
//         this.personRepository = personRepository;
//     }

//     // Create Author
//     @PostMapping("/author")
//     public Author createAuthor(@RequestBody Author author) {
//         return personRepository.save(author);
//     }

//     // Create CoAuthor
//     @PostMapping("/coauthor")
//     public CoAuthor createCoAuthor(@RequestBody CoAuthor coAuthor) {
//         return personRepository.save(coAuthor);
//     }

//     // Get All Persons
//     @GetMapping
//     public List<Person> getAllPersons() {
//         return personRepository.findAll();
//     }
// }

