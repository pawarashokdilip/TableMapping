package com.example.demo.service.impl;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.HospitalDto;
import com.example.demo.entity.Doctor;
import com.example.demo.entity.Hospital;
import com.example.demo.repo.DoctorRepo;
import com.example.demo.repo.HospitalRepository;
import com.example.demo.service.HospitalService;

@Service
public class HospitalServiceImpl implements HospitalService {

    @Autowired
    private HospitalRepository hospitalRepository;

    @Autowired
    private DoctorRepo doctorRepo;

    @Override
    public Hospital createHospital(HospitalDto hospitalDto) {
        Hospital hospital = new Hospital();
        hospital.setName(hospitalDto.getName());
        hospital.setLocation(hospitalDto.getLocation());
        hospital.setAddress(hospitalDto.getAddress());
        hospital.setContactNumber(hospitalDto.getContactNumber());
        hospital.setEmail(hospitalDto.getEmail());
        hospital.setRegistrationNo(hospitalDto.getRegistrationNo());
        hospital.setType(hospitalDto.getType());
        hospital.setCapacity(hospitalDto.getCapacity());
        hospital.setSpecialization(hospitalDto.getSpecialization());
        hospital.setEstablishedYear(hospitalDto.getEstablishedYear());
        hospital.setWebsite(hospitalDto.getWebsite());
        hospital.setStatus(hospitalDto.getStatus());

        // ✅ Handle doctors (One-to-Many relationship)
        if (hospitalDto.getDoctors() != null && !hospitalDto.getDoctors().isEmpty()) {
            for (Doctor doctor : hospitalDto.getDoctors()) {
                doctor.setHospital(hospital); // set back reference
            }
            hospital.setDoctors(hospitalDto.getDoctors());
        }

        return hospitalRepository.save(hospital);
    }

    @Override
    public Hospital updateHospital(Long id, HospitalDto hospitalDto) {
        Optional<Hospital> optionalHospital = hospitalRepository.findById(id);
        if (optionalHospital.isPresent()) {
            Hospital hospital = optionalHospital.get();
            hospital.setName(hospitalDto.getName());
            hospital.setLocation(hospitalDto.getLocation());
            hospital.setAddress(hospitalDto.getAddress());
            hospital.setContactNumber(hospitalDto.getContactNumber());
            hospital.setEmail(hospitalDto.getEmail());
            hospital.setRegistrationNo(hospitalDto.getRegistrationNo());
            hospital.setType(hospitalDto.getType());
            hospital.setCapacity(hospitalDto.getCapacity());
            hospital.setSpecialization(hospitalDto.getSpecialization());
            hospital.setEstablishedYear(hospitalDto.getEstablishedYear());
            hospital.setWebsite(hospitalDto.getWebsite());
            hospital.setStatus(hospitalDto.getStatus());

            // ✅ Update doctor list if provided
            if (hospitalDto.getDoctors() != null && !hospitalDto.getDoctors().isEmpty()) {
                for (Doctor doctor : hospitalDto.getDoctors()) {
                    doctor.setHospital(hospital);
                }
                hospital.setDoctors(hospitalDto.getDoctors());
            }

            return hospitalRepository.save(hospital);
        }
        return null;
    }

    @Override
    public Hospital getHospitalById(Long id) {
        return hospitalRepository.findById(id).orElse(null);
    }

    @Override
    public List<Hospital> getAllHospitals() {
        return hospitalRepository.findAll();
    }

    @Override
    public void deleteHospital(Long id) {
        hospitalRepository.deleteById(id);
    }

    @Override
    public List<Hospital> getHospitalsByLocation(String location) {
        return hospitalRepository.findByLocation(location);
    }

    @Override
    public List<Hospital> getHospitalsByType(String type) {
        return hospitalRepository.findByType(type);
    }

    @Override
    public List<Hospital> getActiveHospitals() {
        return hospitalRepository.findByStatus("Active");
    }
}
