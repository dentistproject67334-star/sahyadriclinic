package com.project.dentistdemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.project.dentistdemo.exception.ResourceNotFoundException;
import com.project.dentistdemo.model.Blogs;
import com.project.dentistdemo.repository.BlogsRepository;
@Service
public class BlogsServiceImpl implements BlogsService {
	@Autowired
	@Qualifier("blogRepo")
	private BlogsRepository blogRepo;
	@Override
	public Blogs insert(Blogs r) {
		// TODO Auto-generated method stub
		return blogRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Blogs r=blogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		blogRepo.deleteById(id);
		
	}

	@Override
	public Blogs update(int id, Blogs r) {
		Blogs rold=blogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		rold.setPhoto(r.getPhoto());
		rold.setTitle(r.getTitle());
		rold.setDescription(r.getDescription());
		return blogRepo.save(rold);
	}

	@Override
	public Blogs search(int id) {
		Blogs rold=blogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		return rold;
	}

	@Override
	public List<Blogs> getAll() {
		// TODO Auto-generated method stub
		return blogRepo.findAll();
	}

}
