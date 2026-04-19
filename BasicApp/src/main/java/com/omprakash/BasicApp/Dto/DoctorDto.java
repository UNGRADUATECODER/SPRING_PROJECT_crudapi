package com.omprakash.BasicApp.Dto;


import com.fasterxml.jackson.annotation.JacksonInject;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.aspectj.bridge.Message;

import java.time.LocalDate;

@Data
public class DoctorDto {

    @NotBlank(  message = "Required field can not empty")
    @Size(min = 3,max = 12 ,message = "name3 should be range  from(3,12")
    private String name;
    private String specialization;
   @Email(message = "email should be valid")
    private String email;
    private Integer age;
    @PastOrPresent(message = "not be past date of joining")
    private LocalDate dateOfJoining;
    @NotNull(message = "not be null")
    @Pattern(regexp = "^(ADMIN|USER)$",message = "the role of employee can be user and admin")
    private String role;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    private boolean isActive;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
