package com.mulla.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mulla.app.entity.Doctor;
import com.mulla.app.service.DoctorService;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
	private final DoctorService doctorService;
	
public DoctorController(DoctorService doctorService) {
		super();
		this.doctorService = doctorService;
	}
@GetMapping
public List<Doctor> retrieveAllDoctor() {
	return doctorService.getAllDoctor();
}
@PostMapping
public Doctor createDoctorRecord(@RequestBody Doctor doctor) {
	return doctorService.addDoctor(doctor);
}
@GetMapping("/{id}")
public Doctor getDoctorRecordById(@PathVariable Long id) {
	return doctorService.getDoctorRecordById(id);
}

@PutMapping("/{id}")
public Doctor updateDoctor(@PathVariable Long id,@RequestBody Doctor doctor) {
	return doctorService.updateDoctor(id, doctor);
}
@DeleteMapping("/{id}")
public String deleteDoctorRecord(@PathVariable Long id) {
	return doctorService.deleteDoctorRecord(id);
}

}
