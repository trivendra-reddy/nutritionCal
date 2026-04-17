package com.protein.calculator.controller;

import com.protein.calculator.model.ProteinRequest;
import com.protein.calculator.model.ProteinResult;
import com.protein.calculator.service.ProteinCalculatorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ProteinController {

    private final ProteinCalculatorService service;

    public ProteinController(ProteinCalculatorService service) {
        this.service = service;
    }

    @PostMapping("/calculate")
    public ResponseEntity<ProteinResult> calculate(@Valid @RequestBody ProteinRequest request) {
        ProteinResult result = service.calculate(request);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "ok"));
    }
}
