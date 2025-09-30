package com.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	
	@GetMapping("/")
	public String Home() {
		return "K8S Demo..";
	}
	@GetMapping("/home")
	public String Home2() {
		return "Welcome to K8S demo2 controller ";
	}
	@GetMapping("/home3")
	public String Home3() {
		return "Welcome to jenkin demo2 controller";
	}

}
