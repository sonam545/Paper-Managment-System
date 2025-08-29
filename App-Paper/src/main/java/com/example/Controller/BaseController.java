package com.example.Controller;

import com.example.Entity.WriterEntity;
import com.example.Entity.AssistantEntity;
import com.example.Entity.BaseEntity;
import com.example.Repository.BaseRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entities")
public class BaseController {

    @Autowired
    private BaseRepository baseRepository;

    @PostMapping("/writer")
    public BaseEntity createWriter(@RequestBody WriterEntity writer) {
        return baseRepository.save(writer);
    }

    @PostMapping("/assistant")
    public BaseEntity createAssistant(@RequestBody AssistantEntity assistant) {
        return baseRepository.save(assistant);
    }

    @GetMapping
    public List<BaseEntity> getAllEntities() {
        return baseRepository.findAll();
    }
}
