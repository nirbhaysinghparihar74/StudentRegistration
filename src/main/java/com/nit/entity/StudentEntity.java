package com.nit.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Student_data")
@Data
public class StudentEntity {

	@Id
	@Column(length = 10)
	private Integer id;
	@Column(length = 25)
	private String name;
	@Column(length = 25)
	private String email;
	@Column(length = 25)
	private String course;
	@Column(length = 25)
	private String timing;
	@Column(name = "Registration_date",length = 25)
	private LocalDateTime date_time;
}
