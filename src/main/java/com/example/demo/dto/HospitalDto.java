package com.example.demo.dto;

import java.util.List;
import com.example.demo.entity.Doctor;

public class HospitalDto {

    private String name;
    private String location;
    private String address;
    private String contactNumber;
    private String email;
    private String registrationNo;
    private String type;
    private Integer capacity;
    private String specialization;
    private String establishedYear;
    private String website;
    private String status;
    private List<Doctor> doctors;

    public String getName() { 
        return name; 
    }
    public void setName(String name) { 
        this.name = name; 
    }

    public String getLocation() { 
        return location; 
    }
    public void setLocation(String location) { 
        this.location = location; 
    }

    public String getAddress() { 
        return address; 
    }
    public void setAddress(String address) { 
        this.address = address; 
    }

    public String getContactNumber() { 
        return contactNumber; 
    }
    public void setContactNumber(String contactNumber) { 
        this.contactNumber = contactNumber; 
    }

    public String getEmail() { 
        return email; 
    }
    public void setEmail(String email) { 
        this.email = email; 
    }

    public String getRegistrationNo() { 
        return registrationNo; 
    }
    public void setRegistrationNo(String registrationNo) { 
        this.registrationNo = registrationNo; 
    }

    public String getType() { 
        return type; 
    }
    public void setType(String type) { 
        this.type = type; 
    }

    public Integer getCapacity() { 
        return capacity; 
    }
    public void setCapacity(Integer capacity) { 
        this.capacity = capacity; 
    }

    public String getSpecialization() { 
        return specialization; 
    }
    public void setSpecialization(String specialization) { 
        this.specialization = specialization; 
    }

    public String getEstablishedYear() { 
        return establishedYear; 
    }
    public void setEstablishedYear(String establishedYear) { 
        this.establishedYear = establishedYear; 
    }

    public String getWebsite() { 
        return website; 
    }
    public void setWebsite(String website) { 
        this.website = website; 
    }

    public String getStatus() { 
        return status; 
    }
    public void setStatus(String status) { 
        this.status = status; 
    }

    public List<Doctor> getDoctors() { 
        return doctors; 
    }
    public void setDoctors(List<Doctor> doctors) { 
        this.doctors = doctors; 
    }
}
