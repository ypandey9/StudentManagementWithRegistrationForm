package com.dt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LogoutController {

	@GetMapping("/out")
	public String userLogout() {
		return "logout";
	}
}
