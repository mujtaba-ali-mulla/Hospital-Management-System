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

import com.mulla.app.entity.Patient;
import com.mulla.app.service.PatientService;


@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {
	private final PatientService patientservice;

	public PatientController(PatientService patientservice) {
		super();
		this.patientservice = patientservice;
	}
	// create new patient record
	@PostMapping
		public Patient createPatient(@RequestBody Patient patient ) {
		Patient patn = patientservice.addPatient(patient);
			return patn;
		}
	@GetMapping
	public List<Patient> getAllPatient() {
		return patientservice.getAllPatient();
	}
	@GetMapping("/{id}")
	public Patient getPatientById(@PathVariable Long id) {
	return	patientservice.getPatientById(id);
	}
	@PutMapping("/{id}")
	public Patient updateStudent(@PathVariable Long id,@RequestBody Patient patient) {
		return patientservice.updateStudent(id, patient);
	}
	@DeleteMapping("/{id}")
	public String deletePatientById(@PathVariable Long id) {
		return patientservice.deletePatient(id);
	}
}
