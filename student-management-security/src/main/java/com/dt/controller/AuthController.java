package com.dt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.dt.dto.RegistrationDto;
import com.dt.model.Role;
import com.dt.model.User;
import com.dt.repository.RoleRepository;
import com.dt.repository.UserRepository;

@Controller
public class AuthController {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@GetMapping("/register")
	public String showRegisterForm(Model model) {

		model.addAttribute("user", new RegistrationDto());
		return "register";
	}

	@PostMapping("/register")
	public String processRegister(@ModelAttribute("user") RegistrationDto registrationDto, Model model) {
		if (userRepository.findByUsername(registrationDto.getUsername()).isPresent()) {

			model.addAttribute("error", "Username already exists");
			return "register";
		}

		if (!registrationDto.getPassword().equals(registrationDto.getConfirmPassword())) {

			model.addAttribute("error", "Passwords do not match");
			return "register";
		}

		User user = new User();
		user.setUsername(registrationDto.getUsername());
		user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
		user.setEnabled(true);

		Role userRole = roleRepository.findByName("ROLE_USER")
				.orElseThrow(() -> new RuntimeException("USER_ROLE not found"));
		user.getRoles().add(userRole);

		userRepository.save(user);

		return "redirect:/login?registered";

	}
}
