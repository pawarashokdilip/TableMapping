package com.example.demo.service;

import java.util.List;
import com.example.demo.dto.HospitalDto;
import com.example.demo.entity.Hospital;

public interface HospitalService {

    Hospital createHospital(HospitalDto hospitalDto);

    Hospital updateHospital(Long id, HospitalDto hospitalDto);

    Hospital getHospitalById(Long id);

    List<Hospital> getAllHospitals();

    void deleteHospital(Long id);

    List<Hospital> getHospitalsByLocation(String location);

    List<Hospital> getHospitalsByType(String type);

    List<Hospital> getActiveHospitals();
}
