package com.omprakash.BasicApp.Controller;


import com.omprakash.BasicApp.Dto.DoctorDto;
import com.omprakash.BasicApp.Models.DoctorModel;
import com.omprakash.BasicApp.Services.DoctorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;
    @PostMapping
    public DoctorModel create(@RequestBody @Valid DoctorDto dto){
        return doctorService.saveDoctor(dto);
    }
    @GetMapping("/{id}")
    public ResponseEntity<DoctorDto> getDoctor(@PathVariable Long id) {

        DoctorDto doctor = doctorService.getDoctorById(id);

        return ResponseEntity.ok(doctor);
    }
    @GetMapping
    public List<DoctorModel> getAll(){
        return doctorService.getAllDoctors();
    }
}
