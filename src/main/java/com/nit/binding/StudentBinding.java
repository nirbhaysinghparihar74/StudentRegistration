package com.nit.binding;

import java.util.Arrays;

public class StudentBinding {

	private Integer id;
	private String name;
	private String email;
	private String course;
	private String[] timing;
	private String date;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String[] getTiming() {
		return timing;
	}
	public void setTiming(String[] timing) {
		this.timing = timing;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	@Override
	public String toString() {
		return "StudentBinding [id=" + id + ", name=" + name + ", email=" + email + ", course=" + course + ", timing="
				+ Arrays.toString(timing) + ", date=" + date + "]";
	}
	
	
}
