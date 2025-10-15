package com.project.dentistdemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.project.dentistdemo.exception.ResourceNotFoundException;
import com.project.dentistdemo.model.Appointment;
import com.project.dentistdemo.model.Register;
import com.project.dentistdemo.repository.AppointmentRepository;

@Service

public class AppointmentServiceImapl implements AppointmentService{

	@Autowired
	@Qualifier("appRepo")
	private AppointmentRepository appRepo;
	@Override
	public Appointment insert(Appointment r) {
		// TODO Auto-generated method stub
		return appRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Appointment r=appRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		appRepo.deleteById(id);
		
	}

	@Override
	public Appointment update(int id, Appointment r) {
		Appointment rold=appRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		rold.setAge(r.getAge());
		rold.setProblems(r.getProblems());
		return appRepo.save(rold);
	}

	@Override
	public Appointment search(int id) {
		Appointment rold=appRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		return rold;
	}

	@Override
	public List<Appointment> getAll() {
		// TODO Auto-generated method stub
		return appRepo.findAll();
	}

	@Override
	public List<Appointment> login(String emailid) {
		// TODO Auto-generated method stub
		return appRepo.findAllByEmailid(emailid);
	}

}
