// package com.example.Controller;

// import com.example.Entity.CoAuthor;
// import com.example.Repository.CoAuthorRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/coauthors")
// public class CoAuthorController {

//     @Autowired
//     private CoAuthorRepository coAuthorRepository;

//     @PostMapping
//     public CoAuthor createCoAuthor(@RequestBody CoAuthor coAuthor) {
//         return coAuthorRepository.save(coAuthor);
//     }

//     @GetMapping
//     public List<CoAuthor> getAllCoAuthors() {
//         return coAuthorRepository.findAll();
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<CoAuthor> getCoAuthorById(@PathVariable int id) {
//         return coAuthorRepository.findById(id)
//             .map(ResponseEntity::ok)
//             .orElse(ResponseEntity.notFound().build());
//     }
// }
