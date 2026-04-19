package com.omprakash.BasicApp.Dto;


import com.fasterxml.jackson.annotation.JsonProperty;

public class PatientDto {
    private String name;
    private String disease;

    @JsonProperty("doctor_id")
    private Long doctor_id;



    public Long getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(Long doctor_id) {
        this.doctor_id = doctor_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }
}
