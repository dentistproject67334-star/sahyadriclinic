package com.project.dentistdemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.project.dentistdemo.exception.ResourceNotFoundException;
import com.project.dentistdemo.model.Blogs;
import com.project.dentistdemo.model.Treatment;
import com.project.dentistdemo.repository.TreatmentRepository;
@Service
public class TreatmentServiceImpl implements TreatmentService{
	@Autowired
	@Qualifier("treatRepo")
	private TreatmentRepository treatRepo;
	@Override
	public Treatment insert(Treatment r) {
		// TODO Auto-generated method stub
		return treatRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Treatment r=treatRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		treatRepo.deleteById(id);
		
	}

	@Override
	public Treatment update(int id, Treatment r) {
		Treatment rold=treatRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		rold.setTphoto(r.getTphoto());
		rold.setTtitle(r.getTtitle());
		rold.setTdescription(r.getTdescription());
		return treatRepo.save(rold);
	}

	@Override
	public Treatment search(int id) {
		Treatment rold=treatRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		return rold;
	}

	@Override
	public List<Treatment> getAll() {
		// TODO Auto-generated method stub
		return  treatRepo.findAll();
	}

}
