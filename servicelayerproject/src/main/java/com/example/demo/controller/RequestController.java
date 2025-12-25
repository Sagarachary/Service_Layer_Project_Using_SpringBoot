package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.service.RequestService;

@Controller
@RequestMapping("/api")
public class RequestController {
	
	int a = 0;
	@Autowired
	RequestService requestService;

	
	public RequestController(RequestService requestService) {
		super();
		this.requestService = requestService;
	}

	@GetMapping("/show")
	String getPage(Model model) {
		String content = requestService.generateMessgae(++a);
		model.addAttribute("message", content);
		return "page";
	}

}
