package com.project.dentistdemo.service;

import java.util.List;

import com.project.dentistdemo.model.Appointment;
import com.project.dentistdemo.model.Register;


public interface AppointmentService {
	Appointment insert(Appointment r);
	void delete(int id);
	Appointment update(int id,Appointment r);
	Appointment search(int id);
	List<Appointment>getAll();
	List<Appointment> login(String emailid);
}
