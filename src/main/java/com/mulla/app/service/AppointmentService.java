package com.mulla.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mulla.app.entity.Appointment;
import com.mulla.app.repository.AppointmentRepo;
@Service
public class AppointmentService {
	private final AppointmentRepo appointmentRepo;
	
public AppointmentService(AppointmentRepo appointmentRepo) {
		super();
		this.appointmentRepo = appointmentRepo;
	}

public List<Appointment> getAllAppointments() {
	List<Appointment>appont = appointmentRepo.findAll();
	if(appont.isEmpty()) {
		throw new RuntimeException("Appointment List is Not Found");
	}
	return appont;
}
public Appointment createAppointment(Appointment appoint) {
	return appointmentRepo.save(appoint);
}
public Appointment getAppointmentRowById(Long id) {
	return appointmentRepo.findById(id).orElseThrow(()->new RuntimeException("Appointment record is not founded by this id"));
	
}
public Appointment updateAppointment(Long id,Appointment appoint) {
	Appointment apint  = appointmentRepo.findById(id).orElseThrow(()->new RuntimeException("Appointment record is not founded by this id"));
	apint.setPatientId(appoint.getPatientId());
	apint.setDoctorId(appoint.getDoctorId());
	apint.setDate(appoint.getDate());
	return appointmentRepo.save(apint);
	
	
}
public String deleteAppointment(Long id) {
	if(appointmentRepo.existsById(id)) {
		return "Appointment record is  deleted Successfully";
	}
	return "Appointment record is not exist with this id";
}
}
