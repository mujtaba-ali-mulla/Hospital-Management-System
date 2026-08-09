package com.mulla.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mulla.app.entity.Doctor;
import com.mulla.app.repository.DoctorRepo;

@Service
public class DoctorService {
	private final DoctorRepo doctorRepo;
	
public DoctorService(DoctorRepo doctorRepo) {
		super();
		this.doctorRepo = doctorRepo;
	}

public List<Doctor> getAllDoctor() {
	List<Doctor> doctor = doctorRepo.findAll();
	if(doctor.isEmpty()) {
		throw new RuntimeException("Doctor list is not found");
	}
	return doctor;
}
public Doctor addDoctor(Doctor doctor) {
	try {
   return 	doctorRepo.save(doctor);
	}catch(Exception e) {
		throw new RuntimeException("Doctor record is not saved");
	}
}
public Doctor getDoctorRecordById(Long id) {
	return doctorRepo.findById(id).orElseThrow(()->new RuntimeException("Doctor record with this id not found"));
}
public Doctor updateDoctor(Long id,Doctor doctor) {
	Doctor existingDoctor = doctorRepo.findById(id).orElseThrow(()->new RuntimeException("Doctor record with this id not found"));
	existingDoctor.setName(doctor.getName());
	existingDoctor.setSpeciality(doctor.getSpeciality());
	return doctorRepo.save(existingDoctor);
}
public String deleteDoctorRecord(Long id) {
	if(doctorRepo.existsById(id)) {
		doctorRepo.deleteById(id);
		return "Doctor record deleted Successfully";
	}
	return "Doctor Record is not found";
}
}
