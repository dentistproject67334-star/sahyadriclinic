package com.project.dentistdemo.service;

import java.util.List;

import com.project.dentistdemo.model.Adminlogin;


public interface AdminloginService {
	Adminlogin insert(Adminlogin r);
	void delete(int id);
	Adminlogin update(int id,Adminlogin r);
	Adminlogin search(int id);
	List<Adminlogin>getAll();
	List<Adminlogin> login(String emailid,String password);
}
