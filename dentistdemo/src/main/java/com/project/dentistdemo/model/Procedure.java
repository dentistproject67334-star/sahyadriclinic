package com.project.dentistdemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
@Entity
@Table(name = "procedures")
public class Procedure {
	  @Id
	     @GeneratedValue(strategy=GenerationType.IDENTITY)
	  private int pid;
	
	  @NotBlank(message="Title can not be blank")
	     private String title;

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}
	  
}
