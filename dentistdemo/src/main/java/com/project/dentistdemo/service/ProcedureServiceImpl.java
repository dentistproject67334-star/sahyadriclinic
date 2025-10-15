package com.project.dentistdemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.project.dentistdemo.exception.ResourceNotFoundException;
import com.project.dentistdemo.model.Procedure;
import com.project.dentistdemo.repository.ProcedureRepository;
@Service
public class ProcedureServiceImpl  implements ProcedureService{
	@Autowired
	@Qualifier("proRepo")
	private ProcedureRepository proRepo;

	@Override
	public Procedure insert(Procedure r) {
		// TODO Auto-generated method stub
		return proRepo.save(r);

	}

	@Override
	public void delete(int id) {
		Procedure r=proRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		proRepo.deleteById(id);
	}

	@Override
	public Procedure update(int id, Procedure r) {
		Procedure rold=proRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		rold.setTitle(r.getTitle());
		return proRepo.save(rold);
	}

	@Override
	public Procedure search(int id) {
		Procedure rold=proRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		return proRepo.save(rold);
	}

	@Override
	public List<Procedure> getAll() {
		// TODO Auto-generated method stub
		return proRepo.findAll();
	}

}
