package com.bsa.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloworld {
	@GetMapping
	public String getmessgage() {
		return "Finally Done";

	}

	@GetMapping
	public String getmatter() {
		return "Finally ";


	}
}
