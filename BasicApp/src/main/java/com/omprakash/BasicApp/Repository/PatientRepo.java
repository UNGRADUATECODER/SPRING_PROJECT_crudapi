package com.omprakash.BasicApp.Repository;

import com.omprakash.BasicApp.Models.PatientModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepo extends JpaRepository<PatientModel,Long> {
}
