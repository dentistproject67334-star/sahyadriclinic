package com.project.dentistdemo.repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.dentistdemo.model.Procedure;

@Repository
@Qualifier("proRepo")
public interface ProcedureRepository extends JpaRepository<Procedure, Integer> {

}



