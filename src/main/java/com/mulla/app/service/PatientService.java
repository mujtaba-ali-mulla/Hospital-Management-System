package com.mulla.app.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.mulla.app.entity.Patient;
import com.mulla.app.repository.PatientRepo;

@Service
public class PatientService {
private final	PatientRepo patientrepo;

public PatientService(PatientRepo patientrepo) {
		super();
		this.patientrepo = patientrepo;
	}

public Patient addPatient(Patient patient) {
	try {
	return patientrepo.save(patient);
	}catch(Exception e) {
	throw new RuntimeException("Patient is not saved");
	}

}
public List<Patient> getAllPatient() {
	List<Patient> patient =  patientrepo.findAll();
	if(patient.isEmpty()) {
		throw new RuntimeException("No Patient Found");
	}
	return patient;
}
public Patient getPatientById(Long id) { 
	return patientrepo.findById(id).orElseThrow(()->new RuntimeException("Patient Not Found"));
}
public Patient updateStudent(Long id,Patient patient) {
	Patient existingPatient  = patientrepo.findById(id).orElseThrow(()->new RuntimeException("Patient Not Found"));
	existingPatient.setName(patient.getName());
	existingPatient.setGender(patient.getGender());
	existingPatient.setAge(patient.getAge());
	return patientrepo.save(existingPatient);
	
}
public String deletePatient(Long id) {
	if(patientrepo.existsById(id)) {
		patientrepo.deleteById(id);
		return "Patient record deleted Successfully";
	}
	return "Patient record is not found";
}
}
