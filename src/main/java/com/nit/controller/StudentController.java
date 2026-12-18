package com.nit.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.hibernate.annotations.Audited;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nit.binding.StudentBinding;
import com.nit.entity.StudentEntity;
import com.nit.repository.StudentRepository;
import com.nit.service.StudentService;

@Controller
public class StudentController {

	@Autowired
	private StudentRepository repository;
	
	@Autowired
	private StudentService  service;

	@GetMapping("/")
	public String showfrom(Model model) {

		model.addAttribute("courselist",
				Arrays.asList("Java full stack", "Python full stack", ".net full stack", "Data science"));

		model.addAttribute("timinglist", Arrays.asList("Morning", "afternoon", "evening","night"));

		model.addAttribute("student", new StudentBinding());

		return "index";

	}
	@PostMapping("/save")
	public String formData(@ModelAttribute("student") StudentBinding binding, Model model
	                    ) {

	    StudentEntity entity = new StudentEntity();
	    BeanUtils.copyProperties(binding, entity);
	    entity.setDate_time(LocalDateTime.now());

	    repository.save(entity);
	    
	    model.addAttribute("courselist",
				Arrays.asList("Java full stack", "Python full stack", ".net full stack", "Data science"));

		model.addAttribute("timinglist", Arrays.asList("Morning", "afternoon", "evening","night"));

		model.addAttribute("student", new StudentBinding());

	    model.addAttribute("msg", "Data added");
	    return "index";
	}
	
	@GetMapping("/view")
	public String viewData(Model model)
	{
		List<StudentEntity> getdata = service.getdata();
		
		model.addAttribute("data", getdata);
		
		return "view";
	}
}
