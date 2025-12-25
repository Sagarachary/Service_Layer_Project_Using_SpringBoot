package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class RequestService {
	
	public String generateMessgae(int x) {
		return "Hello user " + x + " Welcome To Kodnest";
	}

}
