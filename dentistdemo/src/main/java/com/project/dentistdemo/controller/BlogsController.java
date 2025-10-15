package com.project.dentistdemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.dentistdemo.model.Blogs;
import com.project.dentistdemo.model.Register;
import com.project.dentistdemo.service.BlogsService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class BlogsController {
	@Autowired
	private BlogsService es;
	@GetMapping("/blogs")
	public List<Blogs> getallemps()
	{
		List<Blogs> ls=es.getAll();
		return ls;
	}
	@PostMapping("/blogs")
    public ResponseEntity<Blogs> addemp(@Valid @RequestBody Blogs e) {
        Blogs em = es.insert(e);
        return new ResponseEntity<Blogs>(em, HttpStatus.CREATED);
    }
	@DeleteMapping("/blogs/{id}")
    public ResponseEntity<Void> del(@PathVariable("id") int id) {
        es.delete(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
	@PutMapping("/blogs/{id}")
    public ResponseEntity<Blogs> update(@PathVariable("id") int id, @Valid @RequestBody Blogs emp) {
        Blogs em = es.update(id, emp);
        return new ResponseEntity<Blogs>(em, HttpStatus.OK);
    }
	@GetMapping("/blogs/{id}")
    public ResponseEntity<Blogs> search(@PathVariable("id") int id) {
        Blogs em = es.search(id);
        return new ResponseEntity<Blogs>(em, HttpStatus.OK);
    }
}
