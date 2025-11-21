package com.spring.civic.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.civic.dtos.LoginDTO;
import com.spring.civic.dtos.SignUpDTO;
import com.spring.civic.dtos.UserDTO;
import com.spring.civic.service.UserService;

@RestController
@RequestMapping("/app")
public class HomeController {
	
	@Autowired
	UserService userService;
	
	@GetMapping("/test")
	@ResponseBody
	public String test() {
		return "All Set ";
	}
	
	
	@PostMapping("/sign-up")
	public ResponseEntity<UserDTO> signUp(@RequestBody SignUpDTO signupDto){
		UserDTO userDTO=userService.signUp(signupDto);
		return ResponseEntity.ok(userDTO);
	}
	
	@PostMapping("/login")
	public ResponseEntity<UserDTO> login(@RequestBody LoginDTO loginDto) {
	    return ResponseEntity.ok(userService.login(loginDto));
	}
	
}
