package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.StudentEntity;
import com.nit.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository repository;
	
	
	public List<StudentEntity> getdata()
	{
		List<StudentEntity> all = repository.findAll();
		
		
		return all;
		
	}
}
