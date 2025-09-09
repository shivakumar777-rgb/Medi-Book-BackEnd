package com.medibook.controller;

import com.medibook.model.LabTest;
import com.medibook.service.LabTestService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/labtests")
@CrossOrigin(origins = "http://localhost:5173")
public class LabTestController {

    private final LabTestService labTestService;

    @Autowired
    public LabTestController(LabTestService labTestService) {
        this.labTestService = labTestService;
    }

    // Get all tests
    @GetMapping
    public List<LabTest> getAllTests() {
        return labTestService.getAllTests();
    }

    // Get test by id
    @GetMapping("/{id}")
    public ResponseEntity<LabTest> getTestById(@PathVariable Long id) {
        return labTestService.getTestById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Add new test
    @PostMapping
    public LabTest addTest(@RequestBody LabTest labTest) {
        return labTestService.addTest(labTest);
    }

    // Update test
    @PutMapping("/{id}")
    public ResponseEntity<LabTest> updateTest(@PathVariable Long id, @RequestBody LabTest labTest) {
        LabTest updated = labTestService.updateTest(id, labTest);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // Delete test
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTest(@PathVariable Long id) {
        labTestService.deleteTest(id);
        return ResponseEntity.noContent().build();
    }
}
