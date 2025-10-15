package com.project.dentistdemo.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.dentistdemo.model.Appointment;
import com.project.dentistdemo.model.Register;

@Repository
@Qualifier("appRepo")
public interface AppointmentRepository extends JpaRepository<Appointment, Integer>{
	List<Appointment>findAllByEmailid(String emailid);
}
