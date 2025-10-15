package com.project.dentistdemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.project.dentistdemo.exception.ResourceNotFoundException;
import com.project.dentistdemo.model.Adminlogin;
import com.project.dentistdemo.repository.AdminloginRepository;

@Service
public class AdminloginServiceImpl implements AdminloginService{

	@Autowired
	@Qualifier("adminRepo")
	private AdminloginRepository adminRepo;
	@Override
	public Adminlogin insert(Adminlogin r) {
		// TODO Auto-generated method stub
		return adminRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Adminlogin r=adminRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		adminRepo.deleteById(id);
		
	}

	@Override
	public Adminlogin update(int id, Adminlogin r) {
		Adminlogin rold=adminRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		rold.setEmailid(r.getEmailid());
		rold.setPassword(r.getPassword());
		return adminRepo.save(rold);
	}

	@Override
	public Adminlogin search(int id) {
		Adminlogin rold=adminRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		return rold;
	}

	@Override
	public List<Adminlogin> getAll() {
		// TODO Auto-generated method stub
		return adminRepo.findAll();	}

	@Override
	public List<Adminlogin> login(String emailid, String password) {
		// TODO Auto-generated method stub
		return adminRepo.findAllByEmailidAndPassword(emailid, password);
	}

}
