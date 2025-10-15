package com.project.dentistdemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Treatment {
	  @Id
	     @GeneratedValue(strategy=GenerationType.IDENTITY)
	  private int tid;
	  @NotBlank(message="Add Photo")
	  private String tphoto;
	  @NotBlank(message="Title can not be blank")
	     private String ttitle;
	  @NotBlank(message="Description can not be blank")
	     private String tdescription;
	public int getTid() {
		return tid;
	}
	public void setTid(int tid) {
		this.tid = tid;
	}
	public String getTphoto() {
		return tphoto;
	}
	public void setTphoto(String tphoto) {
		this.tphoto = tphoto;
	}
	public String getTtitle() {
		return ttitle;
	}
	public void setTtitle(String ttitle) {
		this.ttitle = ttitle;
	}
	public String getTdescription() {
		return tdescription;
	}
	public void setTdescription(String tdescription) {
		this.tdescription = tdescription;
	}
	  
}
