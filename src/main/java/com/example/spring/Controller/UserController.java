package com.example.spring.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring.DTO.LoginRequest;
import com.example.spring.DTO.LoginResponse;
import com.example.spring.DTO.UpdatePasswordRequestDto;
import com.example.spring.DTO.UserRequestDto;
import com.example.spring.DTO.UserResponseDto;
import com.example.spring.Service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService userService;
	
	@GetMapping("/getUsers")
	public List<UserResponseDto> getUsers()
	{
		return userService.getUsers();
	}
	
	@PostMapping("/register")
	public UserResponseDto addUser(@RequestBody @Valid UserRequestDto request)
	{
		return userService.addUser(request);
	}
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> Login(@RequestBody @Valid LoginRequest request)
	{
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.login(request));
	}
	
	@PostMapping("/updatepassword")
	public String updatePassword(@RequestBody @Valid UpdatePasswordRequestDto request)
	{
		return userService.updatePassword(request);
	}

}
