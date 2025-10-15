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

import com.project.dentistdemo.model.Adminlogin;
import com.project.dentistdemo.model.Appointment;
import com.project.dentistdemo.service.AppointmentService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class AppointmentController {
	@Autowired
	private AppointmentService es;
	@GetMapping("/appointment")
	public List<Appointment> getallemps()
	{
		List<Appointment> ls=es.getAll();
		return ls;
	}
	@PostMapping("/appointment")
    public ResponseEntity<Appointment> addemp(@Valid @RequestBody Appointment e) {
        Appointment em = es.insert(e);
        return new ResponseEntity<Appointment>(em, HttpStatus.CREATED);
    }

	@DeleteMapping("/appointment/{id}")
    public ResponseEntity<Void> del(@PathVariable("id") int id) {
        es.delete(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
	@PutMapping("/appointment/{id}")
    public ResponseEntity<Appointment> update(@PathVariable("id") int id, @Valid @RequestBody Appointment emp) {
        Appointment em = es.update(id, emp);
        return new ResponseEntity<Appointment>(em, HttpStatus.OK);
    }
	@GetMapping("/appointment/{id}")
    public ResponseEntity<Appointment> search(@PathVariable("id") int id) {
        Appointment em = es.search(id);
        return new ResponseEntity<Appointment>(em, HttpStatus.OK);
    }
	@GetMapping("/appointmentem/{emailid}")
    public ResponseEntity<List<Appointment>> login(@PathVariable("emailid") String emailid) {
        List<Appointment> em = es.login(emailid);
        return new ResponseEntity<List<Appointment>>(em, HttpStatus.OK);
    }
	}

	


