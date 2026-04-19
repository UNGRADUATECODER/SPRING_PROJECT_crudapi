package com.omprakash.BasicApp.Services;

import com.omprakash.BasicApp.Dto.DoctorDto;

import com.omprakash.BasicApp.Models.DoctorModel;
import com.omprakash.BasicApp.Repository.DoctorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class DoctorService {

    @Autowired
    private DoctorRepo doctorRepo;

    public DoctorModel saveDoctor(DoctorDto dto){

        // DTO → Entity
        DoctorModel model = new DoctorModel();
        model.setName(dto.getName());
        model.setSpecialization(dto.getSpecialization());
        model.setEmail(dto.getEmail());
        model.setAge(dto.getAge());
        model.setDateOfJoining(dto.getDateOfJoining());
        model.setActive(dto.isActive());
         return doctorRepo.save(model);
    }
    public DoctorDto getDoctorById(Long id) {

        DoctorModel doctor = doctorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        // Model → DTO convert
        DoctorDto dto = new DoctorDto();
        dto.setDateOfJoining(doctor.getDateOfJoining());
        dto.setAge(doctor.getAge());
        dto.setName(doctor.getName());
        dto.setEmail(doctor.getEmail());


        return dto;
    }
    public List<DoctorModel> getAllDoctors(){
        return doctorRepo.findAll();

    }
}

