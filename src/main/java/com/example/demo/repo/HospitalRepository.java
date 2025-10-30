package com.example.demo.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Hospital;

public interface HospitalRepository extends JpaRepository<Hospital, Long> {
    List<Hospital> findByLocation(String location);
    List<Hospital> findByType(String type);
    List<Hospital> findByStatus(String status);
}
