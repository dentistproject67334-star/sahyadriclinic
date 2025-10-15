package com.project.dentistdemo.service;

import java.util.List;

import com.project.dentistdemo.model.Treatment;

public interface TreatmentService {
	Treatment insert(Treatment r);
	void delete(int id);
	Treatment update(int id,Treatment r);
	Treatment search(int id);
	List<Treatment>getAll();
}
