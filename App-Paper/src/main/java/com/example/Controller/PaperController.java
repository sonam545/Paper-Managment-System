// package com.example.Controller;

// import com.example.Entity.Author;
// import com.example.Entity.CoAuthor;
// import com.example.Entity.Paper;
// // import com.example.Repository.AuthorRepository;
// // import com.example.Repository.CoAuthorRepository;
// import com.example.Repository.PaperRepository;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.*;

// @CrossOrigin(origins = "http://localhost:4200")
// @RestController
// @RequestMapping("/api/papers")
// public class PaperController {

//     @Autowired
//     private PaperRepository paperRepository;

//     // @Autowired
//     // private AuthorRepository authorRepository;

//     // @Autowired
//     // private CoAuthorRepository coAuthorRepository;

//     @GetMapping
//     public List<Paper> getAllPapers() {
//         return paperRepository.findAll();
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<Paper> getPaperById(@PathVariable int id) {
//         return paperRepository.findById(id)
//                 .map(ResponseEntity::ok)
//                 .orElse(ResponseEntity.notFound().build());
//     }

//     @PostMapping
//     public ResponseEntity<?> createPaper(@RequestBody Paper paper) {
//         if (paper.getAuthor() == null || paper.getAuthor().getAuthorId() == 0) {
//             return ResponseEntity.badRequest().body("Author is required with valid authorId");
//         }

//         Optional<Author> optionalAuthor = authorRepository.findById(paper.getAuthor().getAuthorId());
//         if (!optionalAuthor.isPresent()) {
//             return ResponseEntity.badRequest().body("Author not found with ID: " + paper.getAuthor().getAuthorId());
//         }

//         paper.setAuthor(optionalAuthor.get());
//         Paper savedPaper = paperRepository.save(paper);
//         return ResponseEntity.ok(savedPaper);
//     }

//     // Create Paper by linking an existing Author ID
// @PostMapping("/authors/{authorId}")
// public Paper createPaperWithAuthor(@PathVariable int authorId, @RequestBody Paper paper) {
//     Author author = authorRepository.findById(authorId)
//             .orElseThrow(() -> new RuntimeException("Author not found with id " + authorId));

//     paper.setAuthor(author);
//     return paperRepository.save(paper);
// }


//     @PutMapping("/{id}")
//     public ResponseEntity<?> updatePaper(@PathVariable int id, @RequestBody Paper updatedPaper) {
//         Optional<Paper> paperOptional = paperRepository.findById(id);
//         if (!paperOptional.isPresent()) {
//             return ResponseEntity.notFound().build();
//         }

//         Paper paper = paperOptional.get();
//         paper.setTitle(updatedPaper.getTitle());
//         paper.setDetails(updatedPaper.getDetails());
//         paper.setContent(updatedPaper.getContent());
//         paper.setAcceptance(updatedPaper.isAcceptance());
//         paper.setTopic(updatedPaper.getTopic());

//         if (updatedPaper.getAuthor() != null && updatedPaper.getAuthor().getAuthorId() != 0) {
//             Optional<Author> optionalAuthor = authorRepository.findById(updatedPaper.getAuthor().getAuthorId());
//             optionalAuthor.ifPresent(paper::setAuthor);
//         }

//         return ResponseEntity.ok(paperRepository.save(paper));
//     }

//     @DeleteMapping("/{id}")
//     public ResponseEntity<String> deletePaper(@PathVariable int id) {
//         if (!paperRepository.existsById(id)) {
//             return ResponseEntity.notFound().build();
//         }

//         paperRepository.deleteById(id);
//         return ResponseEntity.ok("Paper deleted with ID: " + id);
//     }

//     // ✅ Add co-authors to a paper
//     @PostMapping("/{id}/coauthors")
//     public ResponseEntity<?> addCoAuthorsToPaper(@PathVariable int id, @RequestBody List<Integer> coAuthorIds) {
//         Optional<Paper> optionalPaper = paperRepository.findById(id);
//         if (!optionalPaper.isPresent()) {
//             return ResponseEntity.notFound().build();
//         }

//         Paper paper = optionalPaper.get();
//         List<CoAuthor> coAuthors = coAuthorRepository.findAllById(coAuthorIds);
//         paper.getCoAuthors().addAll(coAuthors);
//         paperRepository.save(paper);

//         return ResponseEntity.ok(paper);
//     }
// }
