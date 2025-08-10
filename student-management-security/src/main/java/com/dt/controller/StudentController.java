package com.dt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.dt.model.Student;
import com.dt.repository.StudentRepository;

import jakarta.validation.Valid;

@Controller
public class StudentController {

	@Autowired
	private StudentRepository studentRepository;

	@GetMapping("/")
	public String viewHome(Model model) {

		model.addAttribute("students", studentRepository.findAll());
		
		return "index";
	}
	
	@GetMapping("/add")
	public String addStudentForm(Model model) {
		model.addAttribute("student", new Student());
		return "add-student";
	}
	
	@PostMapping("/save")
	public String saveStudent(@ModelAttribute("student") @Valid Student student,BindingResult result ) {
		
		if(result.hasErrors()){
			return "add-student";
		}
		
		studentRepository.save(student);
		return "redirect:/";
	}
	
	@GetMapping("/edit/{id}")
	public String editStudent(@PathVariable Long id,Model model) {	
		Student student=studentRepository.findById(id).orElseThrow();
		model.addAttribute("student", student);
		 return "add-student";	
	}
	

	
	
	@GetMapping("/delete/{id}")
	public String deleteStudent(@PathVariable Long id) {
		
		studentRepository.deleteById(id);
		return "redirect:/";
	}

}
