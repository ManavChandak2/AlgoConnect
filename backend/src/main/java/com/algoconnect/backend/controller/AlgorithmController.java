package com.algoconnect.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.algoconnect.backend.dto.RunRequest;
import com.algoconnect.backend.model.AlgorithmEntity;
import com.algoconnect.backend.repository.AlgorithmRepository;
import com.algoconnect.backend.service.AlgorithmService;

@RestController
@RequestMapping("/api/algorithms")
public class AlgorithmController {

    private final AlgorithmRepository repository;
    private final AlgorithmService algorithmService;

    public AlgorithmController(AlgorithmRepository repository, AlgorithmService algorithmService) {
        this.repository = repository;
        this.algorithmService = algorithmService;
    }

    // CRUD endpoints for algorithm metadata
    @GetMapping
    public List<AlgorithmEntity> listAll() {
        return repository.findAll();
    }

    @PostMapping
    public AlgorithmEntity create(@RequestBody AlgorithmEntity entity) {
        return repository.save(entity);
    }

    // endpoint to run the algorithm
    @PostMapping("/run")
    public ResponseEntity<?> run(@RequestBody RunRequest req) {
        try {
            Object result = algorithmService.run(req.getAlgorithmName(), req.getInput());
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Execution error: " + e.getMessage());
        }
    }
}
