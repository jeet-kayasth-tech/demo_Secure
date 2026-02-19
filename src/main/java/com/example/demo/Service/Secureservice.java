package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Config.SecurityConfig;
import com.example.demo.DTO.RegisterRequest;
import com.example.demo.Entity.UserSecurityTable;
import com.example.demo.Repo.SecureRepo;

@Service
public class Secureservice {

	@Autowired
	private SecureRepo secureRepo;
	@Autowired
	private BCryptPasswordEncoder securityConfig;

	public String register(String name, String pass) {


	    if (secureRepo.existsByName(name)) {
	        return "User already exists";
	    }
			
		UserSecurityTable userSecurityTable = new UserSecurityTable();

		userSecurityTable.setName(name);
		userSecurityTable.setPass(securityConfig.encode(pass));//encode password then save 
		secureRepo.save(userSecurityTable);
		
		
		return "User Registerd Successfully";
	}

	public List<UserSecurityTable> getalluser(RegisterRequest registerRequest) {
		return secureRepo.findAll();
	}

	public String login(String name, String pass) {

		Optional<UserSecurityTable> optionalUser = secureRepo.findByName(name);

		if (optionalUser.isEmpty()) {
			return "Username not found";
		}

		UserSecurityTable user = optionalUser.get();

		if (!securityConfig.matches(pass, user.getPass() )) {
			return "Invalid password";
		}

		return "Login Successfull \n Welcome " + user.getName();
	}

}
