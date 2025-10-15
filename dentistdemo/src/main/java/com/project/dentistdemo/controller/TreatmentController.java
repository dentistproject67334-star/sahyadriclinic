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

import com.project.dentistdemo.model.Treatment;
import com.project.dentistdemo.service.TreatmentService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class TreatmentController {
	@Autowired
	private TreatmentService es;
	@GetMapping("/treatment")
	public List<Treatment> getallemps()
	{
		List<Treatment> ls=es.getAll();
		return ls;
	}
	@PostMapping("/treatment")
    public ResponseEntity<Treatment> addemp(@Valid @RequestBody Treatment e) {
        Treatment em = es.insert(e);
        return new ResponseEntity<Treatment>(em, HttpStatus.CREATED);
    }
	@DeleteMapping("/treatment/{id}")
    public ResponseEntity<Void> del(@PathVariable("id") int id) {
        es.delete(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
	@PutMapping("/treatment/{id}")
    public ResponseEntity<Treatment> update(@PathVariable("id") int id, @Valid @RequestBody Treatment emp) {
        Treatment em = es.update(id, emp);
        return new ResponseEntity<Treatment>(em, HttpStatus.OK);
    }
	@GetMapping("/treatment/{id}")
    public ResponseEntity<Treatment> search(@PathVariable("id") int id) {
        Treatment em = es.search(id);
        return new ResponseEntity<Treatment>(em, HttpStatus.OK);
    }
}
