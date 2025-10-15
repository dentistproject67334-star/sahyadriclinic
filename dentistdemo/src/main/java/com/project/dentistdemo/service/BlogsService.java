package com.project.dentistdemo.service;

import java.util.List;

import com.project.dentistdemo.model.Blogs;

public interface BlogsService {
	Blogs insert(Blogs r);
	void delete(int id);
	Blogs update(int id,Blogs r);
	Blogs search(int id);
	List<Blogs>getAll();
}
