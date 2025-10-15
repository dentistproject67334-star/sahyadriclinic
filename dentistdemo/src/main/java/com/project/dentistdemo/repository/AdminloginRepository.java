package com.project.dentistdemo.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.dentistdemo.model.Adminlogin;
import com.project.dentistdemo.model.Register;

@Repository
@Qualifier("adminRepo")
public interface AdminloginRepository extends JpaRepository<Adminlogin,Integer>{
	List<Adminlogin>findAllByEmailidAndPassword(String emailid,String password);
}
