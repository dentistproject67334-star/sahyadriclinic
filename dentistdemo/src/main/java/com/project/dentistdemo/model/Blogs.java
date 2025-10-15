package com.project.dentistdemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
@Entity
public class Blogs {
	  @Id
	     @GeneratedValue(strategy=GenerationType.IDENTITY)
	  private int bid;
	  @NotBlank(message="Add Photo")
	  private String photo;
	  @NotBlank(message="Title can not be blank")
	     private String title;
	  @NotBlank(message="Description can not be blank")
	     private String description;
	     
		public int getBid() {
			return bid;
		}
		public void setBid(int bid) {
			this.bid = bid;
		}
		public String getPhoto() {
			return photo;
		}
		public void setPhoto(String photo) {
			this.photo = photo;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
	     
	     
}
