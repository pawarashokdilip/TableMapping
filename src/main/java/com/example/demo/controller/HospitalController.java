package com.example.demo.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.HospitalDto;
import com.example.demo.entity.Hospital;
import com.example.demo.service.HospitalService;

@RestController
@RequestMapping("/api/hospitals")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    // 🟢 Create a new hospital
    @PostMapping
    public ResponseEntity<Hospital> createHospital(@RequestBody HospitalDto hospitalDto) {
        Hospital createdHospital = hospitalService.createHospital(hospitalDto);
        return new ResponseEntity<>(createdHospital, HttpStatus.CREATED);
    }

    // 🟡 Update hospital by ID
    @PutMapping("/{id}")
    public ResponseEntity<Hospital> updateHospital(@PathVariable Long id, @RequestBody HospitalDto hospitalDto) {
        Hospital updatedHospital = hospitalService.updateHospital(id, hospitalDto);
        if (updatedHospital != null) {
            return new ResponseEntity<>(updatedHospital, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // 🔵 Get hospital by ID
    @GetMapping("/{id}")
    public ResponseEntity<Hospital> getHospitalById(@PathVariable Long id) {
        Hospital hospital = hospitalService.getHospitalById(id);
        if (hospital != null) {
            return new ResponseEntity<>(hospital, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // 🟣 Get all hospitals
    @GetMapping
    public ResponseEntity<List<Hospital>> getAllHospitals() {
        List<Hospital> hospitals = hospitalService.getAllHospitals();
        return new ResponseEntity<>(hospitals, HttpStatus.OK);
    }

    // 🔴 Delete hospital by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHospital(@PathVariable Long id) {
        hospitalService.deleteHospital(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // 🟠 Get hospitals by location
    @GetMapping("/location/{location}")
    public ResponseEntity<List<Hospital>> getHospitalsByLocation(@PathVariable String location) {
        List<Hospital> hospitals = hospitalService.getHospitalsByLocation(location);
        return new ResponseEntity<>(hospitals, HttpStatus.OK);
    }

    // ⚪ Get hospitals by type
    @GetMapping("/type/{type}")
    public ResponseEntity<List<Hospital>> getHospitalsByType(@PathVariable String type) {
        List<Hospital> hospitals = hospitalService.getHospitalsByType(type);
        return new ResponseEntity<>(hospitals, HttpStatus.OK);
    }

    // 🟤 Get all active hospitals
    @GetMapping("/active")
    public ResponseEntity<List<Hospital>> getActiveHospitals() {
        List<Hospital> hospitals = hospitalService.getActiveHospitals();
        return new ResponseEntity<>(hospitals, HttpStatus.OK);
    }
}
