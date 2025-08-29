// package com.example.Controller;

// import com.example.Entity.Author;
// import com.example.Repository.AuthorRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;
// import java.util.Optional;

// @CrossOrigin(origins = "http://localhost:4200")
// @RestController
// @RequestMapping("/api/authors")
// public class AuthorController {

//     @Autowired
//     private AuthorRepository authorRepository;

//     @GetMapping
//     public List<Author> getAllAuthors() {
//         return authorRepository.findAll();
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<Author> getAuthorById(@PathVariable int id) {
//         Optional<Author> author = authorRepository.findById(id);
//         return author.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
//     }

//     @PostMapping
//     public ResponseEntity<Author> createAuthor(@RequestBody Author author) {
//         return ResponseEntity.ok(authorRepository.save(author));
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<Author> updateAuthor(@PathVariable int id, @RequestBody Author authorDetails) {
//         return authorRepository.findById(id)
//                 .map(author -> {
//                     author.setName(authorDetails.getName());
//                     author.setEmail(authorDetails.getEmail());
//                     return ResponseEntity.ok(authorRepository.save(author));
//                 })
//                 .orElseGet(() -> ResponseEntity.notFound().build());
//     }

//     @DeleteMapping("/{id}")
//     public ResponseEntity<String> deleteAuthor(@PathVariable int id) {
//         if (authorRepository.existsById(id)) {
//             authorRepository.deleteById(id);
//             return ResponseEntity.ok("Author deleted with ID: " + id);
//         } else {
//             return ResponseEntity.notFound().build();
//         }
//     }
// }
