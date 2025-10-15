package com.project.dentistdemo.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.dentistdemo.model.Register;

@Repository
@Qualifier("regRepo")
public interface RegisterRepository extends JpaRepository<Register, Integer>{
List<Register>findAllByEmailidAndPassword(String emailid,String password);
Register findByEmailid(String emailid);
}
