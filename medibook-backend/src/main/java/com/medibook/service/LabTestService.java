package com.medibook.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.medibook.model.LabTest;
import com.medibook.repository.LabTestRepository;

@Service
public class LabTestService {

    private final LabTestRepository labTestRepository;

    @Autowired
    public LabTestService(LabTestRepository labTestRepository) {
        this.labTestRepository = labTestRepository;
    }

    public List<LabTest> getAllTests() {
        return labTestRepository.findAll();
    }

    public Optional<LabTest> getTestById(Long id) {
        return labTestRepository.findById(id);
    }

    public LabTest addTest(LabTest labTest) {
        return labTestRepository.save(labTest);
    }

    public LabTest updateTest(Long id, LabTest updatedTest) {
        return labTestRepository.findById(id)
                .map(existing -> {
                    existing.setTestName(updatedTest.getTestName());
                    existing.setDescription(updatedTest.getDescription());
                    existing.setPrice(updatedTest.getPrice());
                    return labTestRepository.save(existing);
                })
                .orElse(null);
    }

    public void deleteTest(Long id) {
        labTestRepository.deleteById(id);
    }
}
