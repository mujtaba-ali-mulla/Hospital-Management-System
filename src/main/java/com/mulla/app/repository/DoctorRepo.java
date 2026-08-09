package com.mulla.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mulla.app.entity.Doctor;

@Repository
public interface DoctorRepo extends JpaRepository<Doctor,Long>{

}
