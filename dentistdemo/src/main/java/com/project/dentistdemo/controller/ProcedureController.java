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

import com.project.dentistdemo.model.Procedure;
import com.project.dentistdemo.service.ProcedureService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class ProcedureController {
	@Autowired
	private ProcedureService es;
	@GetMapping("/procedure")
	public List<Procedure> getallemps()
	{
		List<Procedure> ls=es.getAll();
		return ls;
	}
	@PostMapping("/procedure")
    public ResponseEntity<Procedure> addemp(@Valid @RequestBody Procedure e) {
        Procedure em = es.insert(e);
        return new ResponseEntity<Procedure>(em, HttpStatus.CREATED);
    }
	@DeleteMapping("/procedure/{id}")
    public ResponseEntity<Void> del(@PathVariable("id") int id) {
        es.delete(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
	@PutMapping("/procedure/{id}")
    public ResponseEntity<Procedure> update(@PathVariable("id") int id, @Valid @RequestBody Procedure emp) {
        Procedure em = es.update(id, emp);
        return new ResponseEntity<Procedure>(em, HttpStatus.OK);
    }
	@GetMapping("/procedure/{id}")
    public ResponseEntity<Procedure> search(@PathVariable("id") int id) {
        Procedure em = es.search(id);
        return new ResponseEntity<Procedure>(em, HttpStatus.OK);
    }
}

