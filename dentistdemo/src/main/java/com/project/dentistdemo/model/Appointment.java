package com.project.dentistdemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
@Entity
public class Appointment {
	 @Id
     @GeneratedValue(strategy=GenerationType.IDENTITY)
	 private int apid;
	 @NotBlank(message="Treatment cannot be blank")
     private String treatname;
	      @NotBlank(message="Field cannot be blank")
     private String problems;
     @NotBlank(message="Age cannot be blank")
     private String age;
          @NotBlank(message = "EmailId can not be blank")
     @Email(message = "Invalid email id")
     private String emailid;
	public int getApid() {
		return apid;
	}
	public void setApid(int apid) {
		this.apid = apid;
	}
	public String getTreatname() {
		return treatname;
	}
	public void setTraetname(String treatname) {
		this.treatname = treatname;
	}
	public String getProblems() {
		return problems;
	}
	public void setProblems(String problems) {
		this.problems = problems;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
     
}
