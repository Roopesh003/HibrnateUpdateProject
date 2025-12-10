package com.kodnest.UpdateHibernateProject;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="students")
public class Students {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	
	@Column
	String name;
	
	@Column
	int mark;
	
	@Column
	String email;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMark() {
		return mark;
	}
	public void setMark(int mark) {
		this.mark = mark;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	public Students() {
		super();
	}
	
	@Override
	public String toString() {
		return "Students [id=" + id + ", name=" + name + ", mark=" + mark + ", email=" + email + "]";
	}
	public Students(int id, String name, int mark, String email) {
		this.id = id;
		this.name = name;
		this.mark = mark;
		this.email = email;
	}
	public Students(String name, int mark, String email) {
		super();
		this.name = name;
		this.mark = mark;
		this.email = email;
	}
	
	
	
	
}
