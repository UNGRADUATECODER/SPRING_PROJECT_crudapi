package com.omprakash.BasicApp.Repository;

import com.omprakash.BasicApp.Models.DoctorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepo extends JpaRepository<DoctorModel,Long> {
}
