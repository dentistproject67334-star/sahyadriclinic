package com.project.dentistdemo.service;

import java.util.List;

import com.project.dentistdemo.model.Procedure;

public interface ProcedureService {
	Procedure insert(Procedure r);
	void delete(int id);
	Procedure update(int id,Procedure r);
	Procedure search(int id);
	List<Procedure>getAll();
}


