package com.omprakash.BasicApp.Services;


import com.omprakash.BasicApp.Dto.PatientDto;
import com.omprakash.BasicApp.Exception.ResourceNotFoundException;
import com.omprakash.BasicApp.Models.DoctorModel;
import com.omprakash.BasicApp.Models.PatientModel;
import com.omprakash.BasicApp.Repository.DoctorRepo;
import com.omprakash.BasicApp.Repository.PatientRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
   private PatientRepo patientRepo;
    @Autowired
   private DoctorRepo doctorRepo;
    public PatientModel savePatient(PatientDto dto){
        if(dto.getDoctor_id() == null){
            throw new IllegalArgumentException("Doctor ID must not be null");
        }

        DoctorModel doctor = doctorRepo.findById(dto.getDoctor_id())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " ));

        PatientModel patientModel = new PatientModel();
        patientModel.setName(dto.getName());
        patientModel.setDisease(dto.getDisease());
        patientModel.setDoctorModel(doctor);

        return patientRepo.save(patientModel);
    }

    public List<PatientModel> getAllPatients(){
        return patientRepo.findAll();
    }
}
