package com.tnsif.restapi_project7;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
public class controller {
	@GetMapping("/hello")
	public String hello() {
		return "Hello From Spring Boot Application";
	}
}
