package com.pan.panservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PanDetails {

	@Id
	private String panId;
	private String Name;
	private String Fname;
	private Integer cibilScore;
	public String getPanId() {
		return panId;
	}
	public void setPanId(String panId) {
		this.panId = panId;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getFname() {
		return Fname;
	}
	public void setFname(String fname) {
		Fname = fname;
	}
	public Integer getCibilScore() {
		return cibilScore;
	}
	public void setCibilScore(Integer cibilScore) {
		this.cibilScore = cibilScore;
	}
	
}
