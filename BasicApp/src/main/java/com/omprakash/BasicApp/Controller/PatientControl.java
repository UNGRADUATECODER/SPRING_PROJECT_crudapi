package com.omprakash.BasicApp.Controller;


import com.omprakash.BasicApp.Dto.PatientDto;
import com.omprakash.BasicApp.Models.PatientModel;

import com.omprakash.BasicApp.Repository.PatientRepo;
import com.omprakash.BasicApp.Services.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;
import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientControl {
    @Autowired
    private PatientService patientService;
    @PostMapping
    public PatientModel create(@RequestBody PatientDto dto) {
        return patientService.savePatient(dto);

    }

    @GetMapping
    public List<PatientModel> getAll() {
        return patientService.getAllPatients();
    }

}
