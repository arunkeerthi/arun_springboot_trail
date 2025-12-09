package com.example.demo.controller;

import com.example.demo.model.DataEntity;
import com.example.demo.repository.DataRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DataController {

    private final DataRepository repo;

    public DataController(DataRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/save")
    public String save(@RequestBody String message) {
        repo.save(new DataEntity(message));
        return "Saved";
    }

    @GetMapping("/all")
    public List<DataEntity> all() {
        return repo.findAll();
    }
}

