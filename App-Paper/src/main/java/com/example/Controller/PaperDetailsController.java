// package com.example.Controller;

// import com.example.Entity.Paper;
// import com.example.Entity.PaperDetails;
// import com.example.Repository.PaperDetailsRepository;
// import com.example.Repository.PaperRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;
// import java.util.Optional;

// @RestController
// @RequestMapping("/api/paper-details")
// public class PaperDetailsController {

//     @Autowired
//     private PaperDetailsRepository paperDetailsRepository;

//     @Autowired
//     private PaperRepository paperRepository;

//     // ✅ Get all details
//     @GetMapping
//     public List<PaperDetails> getAllDetails() {
//         return paperDetailsRepository.findAll();
//     }

//     // ✅ Get details by ID
//     @GetMapping("/{id}")
//     public Optional<PaperDetails> getDetailsById(@PathVariable int id) {
//         return paperDetailsRepository.findById(id);
//     }

//     // ✅ Create details and link to a Paper
//     @PostMapping("/papers/{paperId}")
//     public PaperDetails createDetails(@PathVariable int paperId, @RequestBody PaperDetails details) {
//         Paper paper = paperRepository.findById(paperId)
//                 .orElseThrow(() -> new RuntimeException("Paper not found with id: " + paperId));

//         details.setPaper(paper);
//         paper.setPaperDetails(details);

//         return paperDetailsRepository.save(details);
//     }

//     // ✅ Update details
//     @PutMapping("/{id}")
//     public PaperDetails updateDetails(@PathVariable int id, @RequestBody PaperDetails updatedDetails) {
//         PaperDetails details = paperDetailsRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("PaperDetails not found with id: " + id));

//         details.setDoi(updatedDetails.getDoi());
//         details.setConferenceName(updatedDetails.getConferenceName());
//         details.setPublicationDate(updatedDetails.getPublicationDate());

//         return paperDetailsRepository.save(details);
//     }

//     // ✅ Delete details
//     @DeleteMapping("/{id}")
//     public String deleteDetails(@PathVariable int id) {
//         paperDetailsRepository.deleteById(id);
//         return "PaperDetails deleted with id: " + id;
//     }
// }
