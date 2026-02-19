package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.RegisterRequest;
import com.example.demo.Entity.UserSecurityTable;
import com.example.demo.Service.Secureservice;

@RestController
public class HomeController {

	@Autowired
	private Secureservice secureservice;

	@PostMapping("/register")
	public String register(@RequestBody RegisterRequest registerRequestDTO) {
		String result = secureservice.register(registerRequestDTO.getName(), registerRequestDTO.getPass());
		return result;
	}

	@GetMapping("/alluser")
	public List<UserSecurityTable> getalluser(RegisterRequest registerRequestDTO) {
		return secureservice.getalluser(registerRequestDTO);
	}

	@GetMapping("/login")
	public String login(@RequestBody RegisterRequest registerRequestDTO) {
		String result = secureservice.login(registerRequestDTO.getName(), registerRequestDTO.getPass());
		return result;
	}

}
