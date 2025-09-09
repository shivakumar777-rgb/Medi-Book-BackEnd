package com.medibook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.medibook.model.LabTest;

public interface LabTestRepository extends JpaRepository<LabTest, Long> {
}
