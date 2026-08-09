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

import com.mulla.app.entity.Appointment;

import com.mulla.app.service.AppointmentService;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {
	private final AppointmentService appointmentService;
	
	public AppointmentController(AppointmentService appointmentService) {
		super();
		this.appointmentService = appointmentService;
	}

	@GetMapping
	public List<Appointment> getAllAppointments() {
		return appointmentService.getAllAppointments();
	}
	@PostMapping
	public Appointment createApppointment(@RequestBody Appointment appointment) {
		return appointmentService.createAppointment(appointment);
	}
	@GetMapping("/{id}")
	public Appointment getAppointmentRowById(@PathVariable Long id) {
		return appointmentService.getAppointmentRowById(id);
	}
	@PutMapping("/{id}")
	public Appointment updateAppointment(@PathVariable Long id,@RequestBody Appointment appoint) {
		return appointmentService.updateAppointment(id, appoint);
	}
	@DeleteMapping("/{id}")
	public String deleteAppointment(@PathVariable Long id) {
		return appointmentService.deleteAppointment(id);
	}

}
